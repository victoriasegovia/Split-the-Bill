package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response;

import java.util.List;

public record GroupResponse(
        Long groupId,
        String name,
        List<String> memberNames
) {}
