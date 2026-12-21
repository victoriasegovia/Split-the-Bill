package com.victoriasegovia.splitthebill.application.usecases;

import java.util.List;

import org.springframework.stereotype.Service;

import com.victoriasegovia.splitthebill.application.dto.GroupDTO;
import com.victoriasegovia.splitthebill.application.mapper.GroupDTOMapper;
import com.victoriasegovia.splitthebill.domain.port.in.ListGroupsPortInbound;
import com.victoriasegovia.splitthebill.domain.port.out.GroupPortOut;

@Service
public class ListGroupsUseCase implements ListGroupsPortInbound {

    private final GroupPortOut groupRepository;
    private final GroupDTOMapper groupDTOMapper;

    public ListGroupsUseCase(GroupPortOut groupRepository, GroupDTOMapper groupDTOMapper) {
        this.groupRepository = groupRepository;
        this.groupDTOMapper = groupDTOMapper;
    }
    
    @Override
    public List<GroupDTO> execute() {
        return groupRepository.findAll().stream()
                .map(groupDTOMapper::domainToDTO)
                .toList();
    }
    
}
