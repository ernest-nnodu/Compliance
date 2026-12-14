package com.jackalcode.compliance.inspection.exception;

import java.util.UUID;

public class InspectionNotFoundException extends RuntimeException {

    public InspectionNotFoundException(UUID inspectionId) {
        super("Inspection with ID " + inspectionId + " not found.");
    }
}
