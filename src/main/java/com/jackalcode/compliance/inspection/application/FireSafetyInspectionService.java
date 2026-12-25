package com.jackalcode.compliance.inspection.application;

import com.jackalcode.compliance.home.exception.ResidentialHomeNotFoundException;
import com.jackalcode.compliance.home.persistence.ResidentialHomeRepository;
import com.jackalcode.compliance.inspection.api.dto.FireSafetyInspectionResponse;
import com.jackalcode.compliance.inspection.domain.FireSafetyInspection;
import com.jackalcode.compliance.inspection.exception.InspectionNotFoundException;
import com.jackalcode.compliance.inspection.persistence.FireSafetyInspectionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class FireSafetyInspectionService {

    private final FireSafetyInspectionRepository inspectionRepository;
    private final ResidentialHomeRepository residentialHomeRepository;

    public FireSafetyInspectionService(
            FireSafetyInspectionRepository inspectionRepository,
            ResidentialHomeRepository residentialHomeRepository) {
        this.inspectionRepository = inspectionRepository;
        this.residentialHomeRepository = residentialHomeRepository;
    }

    @Transactional
    public FireSafetyInspectionResponse startInspection(UUID homeId, UUID initiatedByStaffId) {

        if (!residentialHomeRepository.existsById(homeId)) {
            throw new ResidentialHomeNotFoundException(homeId);
        }

        FireSafetyInspection inspection = FireSafetyInspection.start(homeId, initiatedByStaffId);

        return FireSafetyInspectionResponse.from(inspectionRepository.save(inspection));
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
