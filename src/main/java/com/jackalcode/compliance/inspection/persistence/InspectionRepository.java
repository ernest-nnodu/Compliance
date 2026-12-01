package com.jackalcode.compliance.inspection.persistence;

import com.jackalcode.compliance.inspection.domain.FireSafetyInspection;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InspectionRepository {

    FireSafetyInspection save(FireSafetyInspection inspection);

    Optional<FireSafetyInspection> findById(UUID id);

    List<FireSafetyInspection> getInspections(UUID homeId);
}
