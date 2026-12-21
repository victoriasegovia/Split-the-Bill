package com.victoriasegovia.splitthebill.infraestructure.adapter.in.rest.dto;

import jakarta.validation.constraints.NotBlank;

public record GroupRequest(
        Long groupId,
        @NotBlank
        String name
){}
