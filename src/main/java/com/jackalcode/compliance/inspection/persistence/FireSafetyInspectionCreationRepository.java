package com.jackalcode.compliance.inspection.persistence;

import com.jackalcode.compliance.inspection.domain.FireSafetyInspection;

public interface FireSafetyInspectionCreationRepository {

    FireSafetyInspection add(FireSafetyInspection inspection);
}
