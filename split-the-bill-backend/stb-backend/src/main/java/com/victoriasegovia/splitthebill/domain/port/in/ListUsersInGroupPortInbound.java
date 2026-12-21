package com.victoriasegovia.splitthebill.domain.port.in;

import java.util.List;

import com.victoriasegovia.splitthebill.application.dto.UserDTO;

public interface ListUsersInGroupPortInbound {
    List<UserDTO> execute(Long groupId);
}
