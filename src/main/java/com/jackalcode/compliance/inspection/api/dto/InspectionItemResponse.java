package com.jackalcode.compliance.inspection.api.dto;

import com.jackalcode.compliance.inspection.domain.CheckResult;
import com.jackalcode.compliance.inspection.domain.FireSafetyCheckType;
import com.jackalcode.compliance.inspection.domain.InspectionItem;

import java.util.UUID;

public record InspectionItemResponse(
        UUID id,
        FireSafetyCheckType checkType,
        CheckResult result,
        String observation
) {
    public static InspectionItemResponse from(InspectionItem inspectionItem) {
        return new InspectionItemResponse(
                inspectionItem.getId(),
                inspectionItem.getCheckType(),
                inspectionItem.getResult(),
                inspectionItem.getObservation()
        );
    }
}
