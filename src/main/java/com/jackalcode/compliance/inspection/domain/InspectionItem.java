package com.jackalcode.compliance.inspection.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.jackalcode.compliance.inspection.exception.InvalidInspectionStateException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Objects;
import java.util.UUID;

@Getter
@NoArgsConstructor
@Table(name = "fire_safety_inspection_items")
@Entity
public class InspectionItem {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "check_type")
    private FireSafetyCheckType checkType;

    @Enumerated(EnumType.STRING)
    @Column(name = "result")
    private CheckResult result;

    @Column(name = "observation")
    private String observation;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "fire_safety_inspection_id")
    private FireSafetyInspection inspection;

    private InspectionItem(FireSafetyCheckType checkType) {
        this.id = UUID.randomUUID();
        this.checkType = Objects.requireNonNull(checkType, "checkType cannot be null");
    }

    public static InspectionItem of(FireSafetyCheckType checkType) {
        return new InspectionItem(checkType);
    }

    void recordResult(CheckResult result, String observation) {
        CheckResult resultToRecord = Objects.requireNonNull(result, "result cannot be null");

        //if the result is FAIL, observation is required
        if (resultToRecord == CheckResult.FAIL && (observation == null || observation.isBlank())) {
            throw new InvalidInspectionStateException("Observation is required when check result is FAIL");
        }

        this.result = resultToRecord;
        this.observation = observation;
    }

    public boolean hasResult() {
        return result != null;
    }

    void assignTo(FireSafetyInspection inspection) {
        this.inspection = Objects.requireNonNull(inspection, "inspection cannot be null");
    }
}
