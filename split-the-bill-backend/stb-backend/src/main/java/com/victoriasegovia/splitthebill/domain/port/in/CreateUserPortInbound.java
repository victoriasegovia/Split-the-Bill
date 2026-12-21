package com.victoriasegovia.splitthebill.domain.port.in;

import com.victoriasegovia.splitthebill.application.dto.UserDTO;

public interface CreateUserPortInbound {
    UserDTO execute(UserDTO userDTO, Long groupId);
}
