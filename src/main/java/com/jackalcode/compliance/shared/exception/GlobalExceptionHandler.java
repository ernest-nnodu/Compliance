package com.jackalcode.compliance.shared.exception;

import com.jackalcode.compliance.inspection.exception.IncompleteInspectionException;
import com.jackalcode.compliance.inspection.exception.InspectionItemNotFoundException;
import com.jackalcode.compliance.inspection.exception.InspectionNotFoundException;
import com.jackalcode.compliance.inspection.exception.InvalidInspectionStateException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IncompleteInspectionException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiErrorResponse handleIncompleteInspectionException(IncompleteInspectionException ex) {
        return new ApiErrorResponse(ErrorCode.INCOMPLETE_INSPECTION, ex.getMessage());
    }

    @ExceptionHandler(InvalidInspectionStateException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiErrorResponse handleInvalidInspectionStateException(InvalidInspectionStateException ex) {
        return new ApiErrorResponse(ErrorCode.INVALID_INSPECTION_STATE, ex.getMessage());
    }

    @ExceptionHandler(InspectionItemNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiErrorResponse handleInspectionItemNotFoundException(InspectionItemNotFoundException ex) {
        return new ApiErrorResponse(ErrorCode.INSPECTION_NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(InspectionNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiErrorResponse handleInspectionNotFoundException(InspectionNotFoundException ex) {
        return new ApiErrorResponse(ErrorCode.INSPECTION_NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiErrorResponse handleException(Exception ex) {
        return new ApiErrorResponse(ErrorCode.INTERNAL_SERVER_ERROR, "An unexpected error occurred");
    }
}
