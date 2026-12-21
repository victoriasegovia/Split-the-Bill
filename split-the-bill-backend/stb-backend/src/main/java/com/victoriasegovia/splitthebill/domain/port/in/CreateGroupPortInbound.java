package com.victoriasegovia.splitthebill.domain.port.in;

import com.victoriasegovia.splitthebill.application.dto.GroupDTO;

public interface CreateGroupPortInbound {
    GroupDTO execute(GroupDTO groupDTO);
}
