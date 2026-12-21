package com.victoriasegovia.splitthebill.application.mapper;

import org.springframework.stereotype.Component;

import com.victoriasegovia.splitthebill.application.dto.GroupDTO;
import com.victoriasegovia.splitthebill.domain.model.Group;

@Component
public class GroupDTOMapper {

    public GroupDTO domainToDTO(Group group) {

        return new GroupDTO(
                group.groupId(),
                group.name()
        );
    }
}
