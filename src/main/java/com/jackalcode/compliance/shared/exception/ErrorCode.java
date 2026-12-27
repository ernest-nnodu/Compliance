package com.jackalcode.compliance.shared.exception;

public enum ErrorCode {
    INCOMPLETE_INSPECTION,
    INVALID_INSPECTION_STATE,
    INVALID_REQUEST,
    RESIDENTIAL_HOME_NOT_FOUND,
    INSPECTION_NOT_FOUND,
    INSPECTION_ITEM_NOT_FOUND,
    INTERNAL_SERVER_ERROR;

    @Override
    public String toString() {

        return switch (this) {
            case INCOMPLETE_INSPECTION -> "Incomplete Inspection";
            case INVALID_INSPECTION_STATE -> "Invalid Inspection State";
            case INVALID_REQUEST -> "Invalid Request";
            case RESIDENTIAL_HOME_NOT_FOUND -> "Residential Home Not Found";
            case INSPECTION_NOT_FOUND -> "Inspection Not Found";
            case INSPECTION_ITEM_NOT_FOUND -> "Inspection Item Not Found";
            case INTERNAL_SERVER_ERROR -> "Internal Server Error";
        };
    }
}
