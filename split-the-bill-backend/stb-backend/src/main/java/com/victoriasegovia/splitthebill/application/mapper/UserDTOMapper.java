package com.victoriasegovia.splitthebill.application.mapper;

import org.springframework.stereotype.Component;

import com.victoriasegovia.splitthebill.application.dto.UserDTO;
import com.victoriasegovia.splitthebill.domain.model.User;

@Component
public class UserDTOMapper {

    public UserDTO domainToDTO(User user) {
        return new UserDTO(user.userId(), user.name());
    }
}
