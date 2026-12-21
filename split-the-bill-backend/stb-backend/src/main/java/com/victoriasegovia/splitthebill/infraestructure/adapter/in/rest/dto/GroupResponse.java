package com.victoriasegovia.splitthebill.infraestructure.adapter.in.rest.dto;

import java.util.List;

public record GroupResponse(
        Long groupId,
        String name,
        List<String> memberNames
) {}
