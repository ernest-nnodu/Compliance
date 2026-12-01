package com.jackalcode.compliance.inspection.api;

import com.jackalcode.compliance.inspection.application.FireSafetyInspectionService;
import com.jackalcode.compliance.inspection.domain.FireSafetyInspection;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/homes/{homeId}/fire-safety-inspections")
public class FireSafetyInspectionController {

    private final FireSafetyInspectionService inspectionService;

    public FireSafetyInspectionController(FireSafetyInspectionService inspectionService) {
        this.inspectionService = inspectionService;
    }

    @PostMapping
    public ResponseEntity<FireSafetyInspection> startInspection(@PathVariable UUID homeId) {

        FireSafetyInspection inspection = inspectionService.startInspection(homeId);
        return ResponseEntity.ok(inspection);
    }

    @GetMapping
    public ResponseEntity<List<FireSafetyInspection>> getInspections(@PathVariable UUID homeId) {

        List<FireSafetyInspection> inspections = inspectionService.getInspections(homeId);
        return ResponseEntity.ok(inspections);
    }

    @GetMapping("/{inspectionId}")
    public ResponseEntity<FireSafetyInspection> getInspectionById(
            @PathVariable UUID inspectionId, @PathVariable UUID homeId) {

        FireSafetyInspection inspection = inspectionService.getInspectionById(inspectionId, homeId);
        return ResponseEntity.ok(inspection);
    }
}
