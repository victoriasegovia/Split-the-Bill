package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.handler;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Method;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.method.annotation.ExceptionHandlerMethodResolver;

import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;

class GroupExceptionHandlerTest {

    private final GroupExceptionHandler handler = new GroupExceptionHandler();

    @Test
    void shouldReturnBadRequest() throws Exception {
        assertAll(
                () -> assertEquals(HttpStatus.BAD_REQUEST, statusFor(new IllegalArgumentException())));
    }

    @Test
    void shouldReturnNotFound() throws Exception {
        assertAll(
                () -> assertEquals(HttpStatus.NOT_FOUND, statusFor(new GroupNotFoundException(1L))));
    }

    private HttpStatusCode statusFor(Exception exception) throws Exception {
        Method method = new ExceptionHandlerMethodResolver(GroupExceptionHandler.class).resolveMethod(exception);
        ResponseEntity<?> response = (ResponseEntity<?>) method.invoke(handler);
        return response.getStatusCode();
    }
}
