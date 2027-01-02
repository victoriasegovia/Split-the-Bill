package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.handler;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;

import com.victoriasegovia.splitthebill.domain.exception.ExpenseNotFoundInGroupException;
import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.exception.MemberNotFoundInGroupException;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.ErrorResponse;

class GroupExpenseExceptionHandlerTest {

    private static final Long GROUP_ID = 1L;
    private static final String INVALID_PARAMETER_CODE = "INVALID_PARAMETER";
    private static final String INVALID_PARAMETER_MESSAGE = "Name cannot be blank";
    private static final String INVALID_REQUEST_BODY_MESSAGE = "The request body is invalid or malformed.";
    private static final GroupNotFoundException GROUP_NOT_FOUND = new GroupNotFoundException(GROUP_ID);

    private final GroupExpenseExceptionHandler groupExpenseExceptionHandler = new GroupExpenseExceptionHandler();

    @Test
    void handleInvalidParameter_ShouldSucceed_ReturnBadRequest() {

        ResponseEntity<ErrorResponse> result = groupExpenseExceptionHandler.handleInvalidParameter(new IllegalArgumentException(INVALID_PARAMETER_MESSAGE));

        assertEquals(ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(INVALID_PARAMETER_CODE, INVALID_PARAMETER_MESSAGE)), result);
    }

    @Test
    void handleInvalidRequestBody_ShouldSucceed_ReturnBadRequest() {

        ResponseEntity<ErrorResponse> result = groupExpenseExceptionHandler.handleInvalidRequestBody(mock(MethodArgumentNotValidException.class));

        assertEquals(ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(INVALID_PARAMETER_CODE, INVALID_REQUEST_BODY_MESSAGE)), result);
    }

    @Test
    void handleGroupNotFound_ShouldSucceed_ReturnNotFound() {

        ResponseEntity<ErrorResponse> result = groupExpenseExceptionHandler.handleGroupNotFound(GROUP_NOT_FOUND);

        assertEquals(ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("GROUP_NOT_FOUND", GROUP_NOT_FOUND.getMessage())), result);
    }

    @Test
    void handleMemberNotFoundInGroup_ShouldSucceed_ReturnNotFound() {

        MemberNotFoundInGroupException exception = new MemberNotFoundInGroupException(GROUP_ID);

        ResponseEntity<ErrorResponse> result = groupExpenseExceptionHandler.handleMemberNotFoundInGroup(exception);

        assertEquals(ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("MEMBER_NOT_FOUND_IN_GROUP", exception.getMessage())), result);
    }

    @Test
    void handleExpenseNotFoundInGroup_ShouldSucceed_ReturnNotFound() {

        ExpenseNotFoundInGroupException exception = new ExpenseNotFoundInGroupException(GROUP_ID);

        ResponseEntity<ErrorResponse> result = groupExpenseExceptionHandler.handleExpenseNotFoundInGroup(exception);

        assertEquals(ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("EXPENSE_NOT_FOUND_IN_GROUP", exception.getMessage())), result);
    }
}
