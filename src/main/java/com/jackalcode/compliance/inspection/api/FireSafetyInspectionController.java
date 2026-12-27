package com.jackalcode.compliance.inspection.api;

import com.jackalcode.compliance.inspection.api.dto.FireSafetyInspectionResponse;
import com.jackalcode.compliance.inspection.api.dto.RecordResultRequest;
import com.jackalcode.compliance.inspection.application.FireSafetyInspectionService;
import com.jackalcode.compliance.inspection.application.RecordResultProp;
import com.jackalcode.compliance.inspection.domain.FireSafetyInspection;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/homes/{homeId}/fire-safety-inspections")
public class FireSafetyInspectionController {

    private final FireSafetyInspectionService inspectionService;
    private static final UUID TEMPORARY_STAFF_ID =
            UUID.fromString("00000000-0000-0000-0000-000000000001");

    public FireSafetyInspectionController(FireSafetyInspectionService inspectionService) {
        this.inspectionService = inspectionService;
    }

    @PostMapping
    public ResponseEntity<FireSafetyInspectionResponse> startInspection(
            @PathVariable UUID homeId) {

        var inspectionResponse = inspectionService.startInspection(
                homeId, TEMPORARY_STAFF_ID);

        return ResponseEntity.status(HttpStatus.CREATED).body(inspectionResponse);
    }

    @GetMapping
    public ResponseEntity<List<FireSafetyInspection>> getInspections(@PathVariable UUID homeId) {

        List<FireSafetyInspection> inspections = inspectionService.getInspections(homeId);
        return ResponseEntity.ok(inspections);
    }

    @GetMapping("/{inspectionId}")
    public ResponseEntity<FireSafetyInspection> getInspectionById(
            @PathVariable UUID inspectionId, @PathVariable UUID homeId) {

        FireSafetyInspection inspection = inspectionService.getInspection(inspectionId, homeId);
        return ResponseEntity.ok(inspection);
    }

    @PutMapping("/{inspectionId}/check-items/{checkItemId}/results")
    public ResponseEntity<Void> recordResult(
            @PathVariable UUID homeId,
            @PathVariable UUID inspectionId,
            @PathVariable UUID checkItemId,
            @RequestBody RecordResultRequest recordResultRequest) {

        var recordResultProp = new RecordResultProp(
                homeId,
                inspectionId,
                checkItemId,
                recordResultRequest.result(),
                recordResultRequest.observation()
        );
        inspectionService.recordResult(recordResultProp);
        return ResponseEntity.ok().build();
    }

    @PostMapping("{inspectionId}/complete")
    public ResponseEntity<FireSafetyInspection> completeInspection(
            @PathVariable UUID homeId,
            @PathVariable UUID inspectionId) {
        FireSafetyInspection inspection = inspectionService.completeInspection(inspectionId, homeId);
        return ResponseEntity.ok(inspection);
    }
}
