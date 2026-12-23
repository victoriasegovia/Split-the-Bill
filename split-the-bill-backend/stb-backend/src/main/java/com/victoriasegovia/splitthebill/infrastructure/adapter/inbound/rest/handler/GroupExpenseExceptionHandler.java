package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.victoriasegovia.splitthebill.domain.exception.ExpenseNotFoundInGroupException;
import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.exception.MemberNotFoundInGroupException;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.controller.GroupExpenseController;

@RestControllerAdvice(assignableTypes = GroupExpenseController.class)
public class GroupExpenseExceptionHandler {

    @ExceptionHandler({ MethodArgumentNotValidException.class, IllegalArgumentException.class })
    public ResponseEntity<Void> handleBadRequest() {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    @ExceptionHandler({ GroupNotFoundException.class, MemberNotFoundInGroupException.class,
            ExpenseNotFoundInGroupException.class })
    public ResponseEntity<Void> handleNotFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
