package com.victoriasegovia.splitthebill.application.usecases;

import org.springframework.stereotype.Service;

import com.victoriasegovia.splitthebill.application.dto.GroupDTO;
import com.victoriasegovia.splitthebill.application.mapper.GroupDTOMapper;
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.port.in.CreateGroupPortInbound;
import com.victoriasegovia.splitthebill.domain.port.out.GroupPortOut;

@Service
public class CreateGroupUseCase implements CreateGroupPortInbound {

    private final GroupPortOut groupRepository;
    private final GroupDTOMapper groupDTOMapper;

    public CreateGroupUseCase(GroupPortOut groupRepository, GroupDTOMapper groupDTOMapper) {
        this.groupRepository = groupRepository;
        this.groupDTOMapper = groupDTOMapper;
    }

    @Override
    public GroupDTO execute(GroupDTO groupDTO) {

        Group group = new Group(groupDTO.name());
        Group groupCreated = groupRepository.save(group);

        return groupDTOMapper.domainToDTO(groupCreated);
    }

}
