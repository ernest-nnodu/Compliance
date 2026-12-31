package com.jackalcode.compliance.inspection.api;

import com.jackalcode.compliance.home.exception.ResidentialHomeNotFoundException;
import com.jackalcode.compliance.inspection.api.dto.FireSafetyInspectionResponse;
import com.jackalcode.compliance.inspection.application.FireSafetyInspectionService;
import com.jackalcode.compliance.inspection.domain.InspectionStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FireSafetyInspectionController.class)
public class FireSafetyInspectionControllerTests {

    @MockitoBean
    private FireSafetyInspectionService inspectionService;

    @Autowired
    private MockMvc mockMvc;

    private final UUID inspectionId = UUID.randomUUID();
    private final UUID homeId = UUID.randomUUID();
    private final UUID staffId = UUID.fromString("00000000-0000-0000-0000-000000000001");
    private static final String BASE_URL = "/api/v1/homes/{homeId}/fire-safety-inspections";

    @Test
    @DisplayName("Starting a FireSafetyInspection should return a 201 Created")
    void startInspection_shouldReturnCreated() throws Exception {

        var expectedResponse = new FireSafetyInspectionResponse(
                inspectionId,
                homeId,
                staffId,
                InspectionStatus.IN_PROGRESS,
                Instant.now(),
                null,
                List.of()
        );
        when(inspectionService.startInspection(homeId, staffId)).thenReturn(expectedResponse);

        mockMvc.perform(
                post(BASE_URL, homeId).contentType("application/json"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(inspectionId.toString()))
                .andExpect(jsonPath("$.homeId").value(homeId.toString()))
                .andExpect(jsonPath("$.initiatedByStaffId").value(staffId.toString()))
                .andExpect(jsonPath("$.status").value(InspectionStatus.IN_PROGRESS.name()));

        verify(inspectionService).startInspection(homeId, staffId);

    }

    @Test
    @DisplayName("Starting a FireSafetyInspection with an invalid homeId should return a 400 Bad Request")
    void startInspection_whenHomeIdIsInvalid_shouldReturnBadRequest() throws Exception {

        mockMvc.perform(post(BASE_URL, "invalid UUID").contentType("application/json"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(inspectionService);
    }

    @Test
    @DisplayName("Starting a FireSafetyInspection with a homeId that does not exist should return a 404 Not Found")
    void startInspection_whenHomeIdNotFound_shouldReturnNotFound() throws Exception {

        when(inspectionService.startInspection(homeId, staffId)).thenThrow(new ResidentialHomeNotFoundException(homeId));

        mockMvc.perform(post(BASE_URL, homeId).contentType("application/json"))
                .andExpect(status().isNotFound());

        verify(inspectionService).startInspection(homeId, staffId);
    }

}
