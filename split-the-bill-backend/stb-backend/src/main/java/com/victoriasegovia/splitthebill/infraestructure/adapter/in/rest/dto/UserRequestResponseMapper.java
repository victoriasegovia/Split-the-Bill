package com.victoriasegovia.splitthebill.infraestructure.adapter.in.rest.dto;

import com.victoriasegovia.splitthebill.application.dto.UserDTO;

public final class UserRequestResponseMapper {
    
    private UserRequestResponseMapper() {}

    public static UserResponse domainDTOToResponse(UserDTO userDTO) {
        return new UserResponse(
            userDTO.userId(),
            userDTO.name()
        );
    }

    public static UserDTO requestToDomainDTO(UserRequest userRequest) {
        return new UserDTO(
            userRequest.userId(),
            userRequest.name()
        );
    }
}
