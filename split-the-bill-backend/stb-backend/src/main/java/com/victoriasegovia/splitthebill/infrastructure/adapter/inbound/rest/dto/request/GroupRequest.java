package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.request;

import jakarta.validation.constraints.NotBlank;

public record GroupRequest(
                Long groupId,
                @NotBlank String name) {
}
