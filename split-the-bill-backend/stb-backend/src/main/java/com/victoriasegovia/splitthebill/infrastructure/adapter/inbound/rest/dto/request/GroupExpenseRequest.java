package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record GroupExpenseRequest(
        @NotNull
        String title,
        @NotNull
        @Valid
        GroupMemberRequest payer,
        @NotNull
        Double totalAmount) {}
