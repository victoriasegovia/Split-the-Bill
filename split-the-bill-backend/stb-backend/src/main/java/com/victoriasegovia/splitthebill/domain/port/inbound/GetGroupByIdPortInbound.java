package com.victoriasegovia.splitthebill.domain.port.inbound;

import com.victoriasegovia.splitthebill.domain.model.Group;

public interface GetGroupByIdPortInbound {
    Group get(Long groupId);
}
