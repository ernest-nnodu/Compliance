package com.jackalcode.compliance.inspection.application;

import com.jackalcode.compliance.home.exception.ResidentialHomeNotFoundException;
import com.jackalcode.compliance.home.persistence.ResidentialHomeRepository;
import com.jackalcode.compliance.inspection.api.dto.FireSafetyInspectionResponse;
import com.jackalcode.compliance.inspection.domain.FireSafetyInspection;
import com.jackalcode.compliance.inspection.domain.InspectionStatus;
import com.jackalcode.compliance.inspection.persistence.FireSafetyInspectionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FireSafetyInspectionServiceTests {

    @Mock
    private FireSafetyInspectionRepository inspectionRepository;

    @Mock
    private ResidentialHomeRepository residentialHomeRepository;

    @InjectMocks
    private FireSafetyInspectionService inspectionService;

    @BeforeEach
    void setUp() {
        inspectionService = new FireSafetyInspectionService(inspectionRepository, residentialHomeRepository);
    }

    @Test
    @DisplayName("Starting an inspection for an existing home should save a new inspection")
    void startInspection_whenHomeExists_shouldSaveInspection() {
        UUID homeId = UUID.randomUUID();
        UUID initiatedByStaffId = UUID.randomUUID();
        when(residentialHomeRepository.existsById(homeId)).thenReturn(true);
        when(inspectionRepository.save(any(FireSafetyInspection.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        FireSafetyInspectionResponse inspectionResponse = inspectionService.startInspection(homeId, initiatedByStaffId);

        assertAll(
                () -> assertEquals(homeId, inspectionResponse.homeId()),
                () -> assertEquals(initiatedByStaffId, inspectionResponse.initiatedByStaffId()),
                () -> assertEquals(InspectionStatus.IN_PROGRESS, inspectionResponse.status()),
                () -> assertNotNull(inspectionResponse.startedAt()),
                () -> assertFalse(inspectionResponse.checkItems().isEmpty())
        );
        verify(inspectionRepository).save(any(FireSafetyInspection.class));
    }

    @Test
    @DisplayName("Starting an inspection for an unknown home should reject the request")
    void startInspection_whenHomeDoesNotExist_shouldThrowException() {
        UUID homeId = UUID.randomUUID();
        UUID initiatedByStaffId = UUID.randomUUID();
        when(residentialHomeRepository.existsById(homeId)).thenReturn(false);

        assertThrows(ResidentialHomeNotFoundException.class,
                () -> inspectionService.startInspection(homeId, initiatedByStaffId));

        verify(inspectionRepository, never()).save(any(FireSafetyInspection.class));
    }
}
