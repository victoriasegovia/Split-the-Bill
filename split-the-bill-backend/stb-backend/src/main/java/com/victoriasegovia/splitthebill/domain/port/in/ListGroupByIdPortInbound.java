package com.victoriasegovia.splitthebill.domain.port.in;

import com.victoriasegovia.splitthebill.application.dto.GroupDTO;

public interface ListGroupByIdPortInbound {
    GroupDTO execute(Long groupId);
}
