package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.request;

import jakarta.validation.constraints.NotNull;

public record UserRequest(
    Long userId,
    @NotNull
    String name
) {}
