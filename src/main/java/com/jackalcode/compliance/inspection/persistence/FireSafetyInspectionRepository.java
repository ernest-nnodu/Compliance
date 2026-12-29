package com.jackalcode.compliance.inspection.persistence;

import com.jackalcode.compliance.inspection.domain.FireSafetyInspection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface FireSafetyInspectionRepository extends JpaRepository<FireSafetyInspection, UUID>,
        FireSafetyInspectionCreationRepository {

    Optional<FireSafetyInspection> findByIdAndHomeId(UUID inspectionId, UUID homeId);
}
