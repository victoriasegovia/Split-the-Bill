package com.victoriasegovia.splitthebill.application.port.in;

import java.util.List;
import com.victoriasegovia.splitthebill.application.dto.GroupDTO;

public interface GroupPortIn {

    GroupDTO createGroupUseCase(GroupDTO groupDTO);
    List<GroupDTO> listGroupsUseCase();
    List<String> listGroupMembersUseCase(Long groupId);
    GroupDTO listGroupByIdUseCase(Long groupId);

}