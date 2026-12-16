package com.victoriasegovia.splitthebill.application.port.in;

import java.util.List;

import com.victoriasegovia.splitthebill.application.dto.UserDTO;

public interface UserPortIn {
    UserDTO createUserUseCase(UserDTO userDTO, Long groupId);
    void addUserToGroup (Long userId, Long groupId);
    List<UserDTO> listUsersInGroupUseCase(Long groupId);
}
