package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.handler;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

class GroupExceptionHandlerTest {

    private final GroupExceptionHandler groupExceptionHandler = new GroupExceptionHandler();

    @Test
    void handleBadRequest_ShouldSucceed_ReturnBadRequest() {

        ResponseEntity<Void> result = groupExceptionHandler.handleBadRequest();

        assertEquals(HttpStatus.BAD_REQUEST, result.getStatusCode());
    }

    @Test
    void handleNotFound_ShouldSucceed_ReturnNotFound() {

        ResponseEntity<Void> result = groupExceptionHandler.handleNotFound();

        assertEquals(HttpStatus.NOT_FOUND, result.getStatusCode());
    }
}
