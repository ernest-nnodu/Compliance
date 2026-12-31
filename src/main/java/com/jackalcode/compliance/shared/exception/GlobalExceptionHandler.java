package com.jackalcode.compliance.shared.exception;

import com.jackalcode.compliance.home.exception.ResidentialHomeNotFoundException;
import com.jackalcode.compliance.inspection.exception.IncompleteInspectionException;
import com.jackalcode.compliance.inspection.exception.InspectionItemNotFoundException;
import com.jackalcode.compliance.inspection.exception.InspectionNotFoundException;
import com.jackalcode.compliance.inspection.exception.InvalidInspectionStateException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IncompleteInspectionException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ProblemDetail handleIncompleteInspectionException(IncompleteInspectionException ex) {

        return generateErrorResponse(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                ErrorCode.INCOMPLETE_INSPECTION);
    }

    @ExceptionHandler(InvalidInspectionStateException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ProblemDetail handleInvalidInspectionStateException(InvalidInspectionStateException ex) {
        return generateErrorResponse(
                HttpStatus.CONFLICT,
                ex.getMessage(),
                ErrorCode.INVALID_INSPECTION_STATE
        );
    }

    @ExceptionHandler(InspectionItemNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ProblemDetail handleInspectionItemNotFoundException(InspectionItemNotFoundException ex) {
        return generateErrorResponse(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                ErrorCode.INSPECTION_ITEM_NOT_FOUND
        );
    }

    @ExceptionHandler(InspectionNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ProblemDetail handleInspectionNotFoundException(InspectionNotFoundException ex) {
        return generateErrorResponse(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                ErrorCode.INSPECTION_NOT_FOUND
        );
    }

    @ExceptionHandler(ResidentialHomeNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ProblemDetail handleResidentialHomeNotFoundException(ResidentialHomeNotFoundException ex) {
        return generateErrorResponse(
                HttpStatus.NOT_FOUND,
                ex.getMessage(),
                ErrorCode.RESIDENTIAL_HOME_NOT_FOUND
        );
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ProblemDetail handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException ex) {
        return generateErrorResponse(
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                ErrorCode.INVALID_REQUEST
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ProblemDetail handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error -> errors.put(
                        error.getField(),
                        error.getDefaultMessage()
                ));

        var errorResponse = generateErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Request validation failed",
                ErrorCode.INVALID_REQUEST
        );

        errorResponse.setProperty("errors", errors);
        return errorResponse;
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ProblemDetail handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
        return generateErrorResponse(
                HttpStatus.BAD_REQUEST,
                "Request body is invalid or missing",
                ErrorCode.INVALID_REQUEST
        );
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ProblemDetail handleException(Exception ex) {
        return generateErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexpected error occurred",
                ErrorCode.INTERNAL_SERVER_ERROR
        );
    }

    private ProblemDetail generateErrorResponse(HttpStatus status, String message, ErrorCode errorCode) {
        var problem = ProblemDetail.forStatusAndDetail(status, message);
        problem.setTitle(errorCode.toString());
        problem.setProperty("timestamp", Instant.now());
        return problem;
    }
}
