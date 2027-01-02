package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.handler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import com.victoriasegovia.splitthebill.domain.exception.ExpenseNotFoundInGroupException;
import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.exception.MemberNotFoundInGroupException;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.controller.GroupExpenseController;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.ErrorResponse;

import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice(assignableTypes = GroupExpenseController.class)
public class GroupExpenseExceptionHandler {

    private static final String INVALID_PARAMETER_CODE = "INVALID_PARAMETER";
    private static final String INVALID_REQUEST_BODY_MESSAGE = "The request body is invalid or malformed.";
    private static final String GROUP_NOT_FOUND_CODE = "GROUP_NOT_FOUND";
    private static final String MEMBER_NOT_FOUND_IN_GROUP_CODE = "MEMBER_NOT_FOUND_IN_GROUP";
    private static final String EXPENSE_NOT_FOUND_IN_GROUP_CODE = "EXPENSE_NOT_FOUND_IN_GROUP";

    private static final Logger logger = LoggerFactory.getLogger(GroupExpenseExceptionHandler.class);

    @ExceptionHandler({ IllegalArgumentException.class, MethodArgumentTypeMismatchException.class,
            ConstraintViolationException.class, HandlerMethodValidationException.class })
    public ResponseEntity<ErrorResponse> handleInvalidParameter(Exception ex) {
        logger.warn("Invalid parameter: {}", ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse(INVALID_PARAMETER_CODE, ex.getMessage()));
    }

    @ExceptionHandler({ MethodArgumentNotValidException.class, HttpMessageNotReadableException.class })
    public ResponseEntity<ErrorResponse> handleInvalidRequestBody(Exception ex) {
        logger.warn("Invalid request body: {}", ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(INVALID_PARAMETER_CODE, INVALID_REQUEST_BODY_MESSAGE));
    }

    @ExceptionHandler(GroupNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleGroupNotFound(GroupNotFoundException ex) {
        logger.warn("Group not found: {}", ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse(GROUP_NOT_FOUND_CODE, ex.getMessage()));
    }

    @ExceptionHandler(MemberNotFoundInGroupException.class)
    public ResponseEntity<ErrorResponse> handleMemberNotFoundInGroup(MemberNotFoundInGroupException ex) {
        logger.warn("Member not found in group: {}", ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(MEMBER_NOT_FOUND_IN_GROUP_CODE, ex.getMessage()));
    }

    @ExceptionHandler(ExpenseNotFoundInGroupException.class)
    public ResponseEntity<ErrorResponse> handleExpenseNotFoundInGroup(ExpenseNotFoundInGroupException ex) {
        logger.warn("Expense not found in group: {}", ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(EXPENSE_NOT_FOUND_IN_GROUP_CODE, ex.getMessage()));
    }
}
