package com.jackalcode.compliance.inspection.persistence;

import com.jackalcode.compliance.inspection.domain.FireSafetyInspection;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryFIreSafetyInspectionRepository implements InspectionRepository {

    private final Map<UUID, FireSafetyInspection> storage = new ConcurrentHashMap<>();

    @Override
    public FireSafetyInspection save(FireSafetyInspection inspection) {

        storage.put(inspection.getId(), inspection);
        return inspection;
    }

    @Override
    public Optional<FireSafetyInspection> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Optional<FireSafetyInspection> findByIdAndHomeId(UUID inspectionId, UUID homeId) {
        return Optional.ofNullable(storage.get(inspectionId))
                .filter(inspection -> inspection.getHomeId().equals(homeId));
    }

    @Override
    public List<FireSafetyInspection> getInspections(UUID homeId) {
        return storage.values().stream()
                .filter(inspection -> inspection.getHomeId().equals(homeId))
                .toList();
    }
}
