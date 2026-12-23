package com.victoriasegovia.splitthebill.domain.model;

import java.util.Objects;

public record GroupExpense(
        Long expenseId,
        String title,
        GroupMember payer,
        double totalAmount) {

    private static final String TITLE_NOT_NULL = "Expense title cannot be null";
    private static final String TITLE_NOT_BLANK = "Expense title cannot be blank";
    private static final String PAYER_NOT_NULL = "Expense payer cannot be null";
    private static final String AMOUNT_NOT_POSITIVE = "Total amount must be positive";
    private static final double MIN_AMOUNT = 0;

    public GroupExpense {

        Objects.requireNonNull(title, TITLE_NOT_NULL);
        Objects.requireNonNull(payer, PAYER_NOT_NULL);
        
        if (title.isBlank()) {
            throw new IllegalArgumentException(TITLE_NOT_BLANK);
        }

        if (totalAmount <= MIN_AMOUNT) {
            throw new IllegalArgumentException(AMOUNT_NOT_POSITIVE);
        }

        title = title.trim();
    }
}
