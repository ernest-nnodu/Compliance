package com.jackalcode.compliance.inspection.persistence;

import com.jackalcode.compliance.inspection.domain.FireSafetyCheckType;
import com.jackalcode.compliance.inspection.domain.FireSafetyInspection;
import com.jackalcode.compliance.inspection.domain.InspectionStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.jdbc.core.JdbcTemplate;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@Testcontainers
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class FireSafetyInspectionRepositoryTests {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgresContainer =
            new PostgreSQLContainer<>("postgres:18-alpine");

    @Autowired
    private FireSafetyInspectionRepository inspectionRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    @DisplayName("Saving a started inspection should persist its checklist items")
    void save_whenInspectionStarted_shouldPersistChecklistItems() {
        UUID homeId = UUID.randomUUID();
        UUID initiatedByStaffId = UUID.randomUUID();
        jdbcTemplate.update("INSERT INTO residential_homes (id, name) VALUES (?, ?)", homeId, "Green House");

        FireSafetyInspection inspection = FireSafetyInspection.start(homeId, initiatedByStaffId);
        FireSafetyInspection savedInspection = inspectionRepository.saveAndFlush(inspection);
        entityManager.clear();

        FireSafetyInspection reloadedInspection = inspectionRepository.findById(savedInspection.getId())
                .orElseThrow();

        assertAll(
                () -> assertEquals(homeId, reloadedInspection.getHomeId()),
                () -> assertEquals(initiatedByStaffId, reloadedInspection.getInitiatedByStaffId()),
                () -> assertEquals(InspectionStatus.IN_PROGRESS, reloadedInspection.getStatus()),
                () -> assertNotNull(reloadedInspection.getStartedAt()),
                () -> assertNull(reloadedInspection.getCompletedAt()),
                () -> assertEquals(FireSafetyCheckType.values().length, reloadedInspection.getCheckItems().size()),
                () -> assertTrue(reloadedInspection.getCheckItems().stream().allMatch(item -> item.getResult() == null))
        );
    }
}
