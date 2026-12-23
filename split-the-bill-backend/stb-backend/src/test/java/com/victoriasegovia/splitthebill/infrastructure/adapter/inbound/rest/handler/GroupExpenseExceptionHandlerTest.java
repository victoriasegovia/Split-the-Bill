package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.handler;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Method;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.method.annotation.ExceptionHandlerMethodResolver;

import com.victoriasegovia.splitthebill.domain.exception.ExpenseNotFoundInGroupException;
import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.exception.MemberNotFoundInGroupException;

class GroupExpenseExceptionHandlerTest {

    private final GroupExpenseExceptionHandler handler = new GroupExpenseExceptionHandler();

    @Test
    void shouldReturnBadRequest() throws Exception {
        assertAll(
                () -> assertEquals(HttpStatus.BAD_REQUEST, statusFor(new IllegalArgumentException())));
    }

    @Test
    void shouldReturnNotFound() throws Exception {
        assertAll(
                () -> assertEquals(HttpStatus.NOT_FOUND, statusFor(new GroupNotFoundException(1L))),
                () -> assertEquals(HttpStatus.NOT_FOUND, statusFor(new MemberNotFoundInGroupException(1L))),
                () -> assertEquals(HttpStatus.NOT_FOUND, statusFor(new ExpenseNotFoundInGroupException(1L))));
    }

    private HttpStatusCode statusFor(Exception exception) throws Exception {
        Method method = new ExceptionHandlerMethodResolver(GroupExpenseExceptionHandler.class).resolveMethod(exception);
        ResponseEntity<?> response = (ResponseEntity<?>) method.invoke(handler);
        return response.getStatusCode();
    }
}
