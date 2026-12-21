package com.victoriasegovia.splitthebill.application.usecases;

import java.util.List;

import org.springframework.stereotype.Service;

import com.victoriasegovia.splitthebill.application.dto.UserDTO;
import com.victoriasegovia.splitthebill.application.mapper.UserDTOMapper;
import com.victoriasegovia.splitthebill.domain.port.in.ListUsersInGroupPortInbound;
import com.victoriasegovia.splitthebill.domain.port.out.UserPortOut;

@Service
public class ListUsersInGroupUseCase implements ListUsersInGroupPortInbound {

    private final UserPortOut userRepository;
    private final UserDTOMapper userDTOMapper;

    public ListUsersInGroupUseCase(UserPortOut userRepository, UserDTOMapper userDTOMapper) {
        this.userRepository = userRepository;
        this.userDTOMapper = userDTOMapper;
    }

    @Override
    public List<UserDTO> execute(Long groupId) {
        return userRepository.findAllByGroupId(groupId).stream()
                .map(userDTOMapper::domainToDTO)
                .toList();
    }
}
