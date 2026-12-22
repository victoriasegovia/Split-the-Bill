package com.victoriasegovia.splitthebill.domain.exception;

public class ExpenseNotFoundInGroupException extends RuntimeException {
    
    public ExpenseNotFoundInGroupException(Long groupId) {
        super("Expense not found in group with id: " + groupId);
    }
}
