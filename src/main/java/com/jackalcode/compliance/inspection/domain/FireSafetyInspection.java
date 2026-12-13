package com.jackalcode.compliance.inspection.domain;

import com.jackalcode.compliance.inspection.exception.IncompleteInspectionException;
import com.jackalcode.compliance.inspection.exception.InspectionItemNotFoundException;
import com.jackalcode.compliance.inspection.exception.InvalidInspectionStateException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Getter
@NoArgsConstructor
@Table(name = "fire_safety_inspections")
@Entity
public class FireSafetyInspection {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "residential_home_id")
    private UUID homeId;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private InspectionStatus status;

    @Column(name = "started_at")
    private Instant startedAt;

    @Column(name = "completed_at")
    private Instant completedAt;

    @OneToMany
    private List<InspectionItem> checkItems;

    private FireSafetyInspection(UUID homeId) {
        this.id = UUID.randomUUID();
        this.homeId = Objects.requireNonNull(homeId, "homeId cannot be null");
        this.status = InspectionStatus.IN_PROGRESS;
        this.startedAt = Instant.now();

        //Initialise inspection items
        this.checkItems = Arrays.stream(FireSafetyCheckType.values())
                .map(InspectionItem::of)
                .toList();
    }

    public static FireSafetyInspection start(UUID homeId) {
        return new FireSafetyInspection(homeId);
    }

    public void recordResult(UUID inspectionItemId, CheckResult result, String observation) {

        //Inspection must be in progress to record a result
        ensureInProgress();
        InspectionItem inspectionItemToUpdate = findCheckItem(inspectionItemId);
        inspectionItemToUpdate.recordResult(result, observation);
    }

    public void complete() {

        //Inspection must be in progress to complete it
        ensureInProgress();

        //All inspection items must have a result to complete the inspection
        if (!allCheckItemsHaveResult()) {
            throw new IncompleteInspectionException("Cannot complete inspection: Not all inspection items have a result.");
        }

        this.status = InspectionStatus.COMPLETED;
        this.completedAt = Instant.now();
    }

    public List<InspectionItem> getCheckItems() {
        return List.copyOf(checkItems);
    }

    private void ensureInProgress() {
        if (status != InspectionStatus.IN_PROGRESS) {
            throw new InvalidInspectionStateException("Cannot record result: Inspection is not in progress.");
        }
    }

    private InspectionItem findCheckItem(UUID inspectionItemId) {

        return checkItems.stream()
                .filter(item -> item.getId().equals(inspectionItemId))
                .findFirst()
                .orElseThrow(() -> new InspectionItemNotFoundException(inspectionItemId));
    }

    private boolean allCheckItemsHaveResult() {

        return checkItems.stream()
                .allMatch(InspectionItem::hasResult);
    }
}
