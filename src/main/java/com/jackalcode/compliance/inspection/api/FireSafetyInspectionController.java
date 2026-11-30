package com.jackalcode.compliance.inspection.api;

import com.jackalcode.compliance.inspection.application.FireSafetyInspectionService;
import com.jackalcode.compliance.inspection.domain.FireSafetyInspection;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
