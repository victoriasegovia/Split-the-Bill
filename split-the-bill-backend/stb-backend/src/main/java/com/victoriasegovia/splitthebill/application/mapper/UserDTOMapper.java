package com.victoriasegovia.splitthebill.application.mapper;

import com.victoriasegovia.splitthebill.application.dto.UserDTO;
import com.victoriasegovia.splitthebill.domain.model.User;

public class UserDTOMapper {
    
    public UserDTOMapper() {
    }

    public static UserDTO domainToDTO(User user) {
        return new UserDTO(user.userId(), user.name());
    }
}
