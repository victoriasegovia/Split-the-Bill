package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record ExpenseRequest(
        Long expenseId,
        @NotNull
        String title,
        @NotNull
        @Valid
        UserRequest payer,
        @NotNull
        Long groupId,
        @NotNull
        Double totalAmount) {}
