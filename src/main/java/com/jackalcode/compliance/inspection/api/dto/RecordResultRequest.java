package com.jackalcode.compliance.inspection.api.dto;

import com.jackalcode.compliance.inspection.domain.CheckResult;

public record RecordResultRequest(
        CheckResult result,
        String observation
) {
}
