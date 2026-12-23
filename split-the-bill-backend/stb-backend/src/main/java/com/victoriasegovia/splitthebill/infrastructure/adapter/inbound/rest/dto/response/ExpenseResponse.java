package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response;

public record ExpenseResponse(
        Long expenseId,
        String title,
        Long payerId,
        Long groupId,
        double totalAmount) {}
