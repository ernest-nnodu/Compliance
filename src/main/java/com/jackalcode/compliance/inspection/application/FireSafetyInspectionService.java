package com.jackalcode.compliance.inspection.application;

import com.jackalcode.compliance.inspection.domain.FireSafetyInspection;
import com.jackalcode.compliance.inspection.exception.InspectionNotFoundException;
import com.jackalcode.compliance.inspection.persistence.FireSafetyInspectionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class FireSafetyInspectionService {

    private final FireSafetyInspectionRepository inspectionRepository;

    public FireSafetyInspectionService(FireSafetyInspectionRepository inspectionRepository) {
        this.inspectionRepository = inspectionRepository;
    }

    public FireSafetyInspection startInspection(UUID homeId) {

        FireSafetyInspection inspection = FireSafetyInspection.start(homeId);

        return inspectionRepository.save(inspection);
    }

    public List<FireSafetyInspection> getInspections(UUID homeId) {
        return inspectionRepository.findAll().stream()
                .filter(inspection -> inspection.getHomeId().equals(homeId))
                .toList();
    }

    public FireSafetyInspection getInspection(UUID inspectionId, UUID homeId) {

        return retrieveInspection(inspectionId, homeId);
    }

    public void recordResult(RecordResultProp resultProp) {
        FireSafetyInspection inspection = retrieveInspection(resultProp.inspectionId(), resultProp.homeId());
        inspection.recordResult(resultProp.checkItemId(), resultProp.result(), resultProp.observation());
        inspectionRepository.save(inspection);
    }

    public FireSafetyInspection completeInspection(UUID inspectionId, UUID homeId) {
        FireSafetyInspection inspection = retrieveInspection(inspectionId, homeId);
        inspection.complete();
        inspectionRepository.save(inspection);
        return inspection;
    }

    private FireSafetyInspection retrieveInspection(UUID inspectionId, UUID homeId) {
        return inspectionRepository.findByIdAndHomeId(inspectionId, homeId)
                .orElseThrow(() -> new InspectionNotFoundException(inspectionId));
    }
}
