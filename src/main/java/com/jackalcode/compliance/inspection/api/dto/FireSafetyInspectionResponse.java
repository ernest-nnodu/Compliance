package com.jackalcode.compliance.inspection.api.dto;

import com.jackalcode.compliance.inspection.domain.FireSafetyInspection;
import com.jackalcode.compliance.inspection.domain.InspectionStatus;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public record FireSafetyInspectionResponse(
        UUID id,
        UUID homeId,
        UUID initiatedByStaffId,
        InspectionStatus status,
        Instant startedAt,
        Instant completedAt,
        List<InspectionItemResponse> checkItems
) {
    public static FireSafetyInspectionResponse from(FireSafetyInspection inspection) {
        return new FireSafetyInspectionResponse(
                inspection.getId(),
                inspection.getHomeId(),
                inspection.getInitiatedByStaffId(),
                inspection.getStatus(),
                inspection.getStartedAt(),
                inspection.getCompletedAt(),
                inspection.getCheckItems().stream()
                        .map(InspectionItemResponse::from)
                        .toList()
        );
    }
}
