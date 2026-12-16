package com.victoriasegovia.splitthebill.application.mapper;

import com.victoriasegovia.splitthebill.application.dto.GroupDTO;
import com.victoriasegovia.splitthebill.domain.model.Group;

public class GroupDTOMapper {

    private GroupDTOMapper() {
    }

    public static GroupDTO domainToDTO(Group group) {

        return new GroupDTO(
                group.groupId(),
                group.name()
        );
    }
}
