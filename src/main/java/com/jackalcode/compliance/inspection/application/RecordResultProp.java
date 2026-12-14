package com.jackalcode.compliance.inspection.application;

import com.jackalcode.compliance.inspection.domain.CheckResult;

import java.util.UUID;

public record RecordResultProp(
        UUID homeId,
        UUID inspectionId,
        UUID checkItemId,
        CheckResult result,
        String observation
) {
}
