package com.jackalcode.compliance.home.exception;

import java.util.UUID;

public class ResidentialHomeNotFoundException extends RuntimeException {

    public ResidentialHomeNotFoundException(UUID homeId) {
        super("Residential home not found: " + homeId);
    }
}
