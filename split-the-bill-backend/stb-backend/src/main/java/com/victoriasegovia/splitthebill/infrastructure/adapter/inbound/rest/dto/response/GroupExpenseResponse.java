package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response;

public record GroupExpenseResponse(
        Long expenseId,
        String title,
        Long payerId,
        Long groupId,
        double totalAmount) {}
