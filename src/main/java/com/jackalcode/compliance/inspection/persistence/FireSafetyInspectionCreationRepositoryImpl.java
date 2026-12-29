package com.jackalcode.compliance.inspection.persistence;

import com.jackalcode.compliance.inspection.domain.FireSafetyInspection;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;

@Repository
public class FireSafetyInspectionCreationRepositoryImpl implements FireSafetyInspectionCreationRepository{

    private final EntityManager entityManager;

    public FireSafetyInspectionCreationRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public FireSafetyInspection add(FireSafetyInspection inspection) {

        // Enforce that the inspection is new and not already persisted
        entityManager.persist(inspection);
        return inspection;
    }
}
