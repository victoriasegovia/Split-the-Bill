package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.handler;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;

import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.exception.MemberNotFoundInGroupException;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.ErrorResponse;

class GroupMemberExceptionHandlerTest {

    private static final Long GROUP_ID = 1L;
    private static final String INVALID_PARAMETER_CODE = "INVALID_PARAMETER";
    private static final String INVALID_PARAMETER_MESSAGE = "Name cannot be blank";
    private static final String INVALID_REQUEST_BODY_MESSAGE = "The request body is invalid or malformed.";
    private static final GroupNotFoundException GROUP_NOT_FOUND = new GroupNotFoundException(GROUP_ID);

    private final GroupMemberExceptionHandler groupMemberExceptionHandler = new GroupMemberExceptionHandler();

    @Test
    void handleInvalidParameter_ShouldSucceed_ReturnBadRequest() {

        ResponseEntity<ErrorResponse> result = groupMemberExceptionHandler.handleInvalidParameter(new IllegalArgumentException(INVALID_PARAMETER_MESSAGE));

        assertEquals(ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(INVALID_PARAMETER_CODE, INVALID_PARAMETER_MESSAGE)), result);
    }

    @Test
    void handleInvalidRequestBody_ShouldSucceed_ReturnBadRequest() {

        ResponseEntity<ErrorResponse> result = groupMemberExceptionHandler.handleInvalidRequestBody(mock(MethodArgumentNotValidException.class));

        assertEquals(ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(INVALID_PARAMETER_CODE, INVALID_REQUEST_BODY_MESSAGE)), result);
    }

    @Test
    void handleGroupNotFound_ShouldSucceed_ReturnNotFound() {

        ResponseEntity<ErrorResponse> result = groupMemberExceptionHandler.handleGroupNotFound(GROUP_NOT_FOUND);

        assertEquals(ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("GROUP_NOT_FOUND", GROUP_NOT_FOUND.getMessage())), result);
    }

    @Test
    void handleMemberNotFoundInGroup_ShouldSucceed_ReturnNotFound() {

        MemberNotFoundInGroupException exception = new MemberNotFoundInGroupException(GROUP_ID);

        ResponseEntity<ErrorResponse> result = groupMemberExceptionHandler.handleMemberNotFoundInGroup(exception);

        assertEquals(ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("MEMBER_NOT_FOUND_IN_GROUP", exception.getMessage())), result);
    }
}
