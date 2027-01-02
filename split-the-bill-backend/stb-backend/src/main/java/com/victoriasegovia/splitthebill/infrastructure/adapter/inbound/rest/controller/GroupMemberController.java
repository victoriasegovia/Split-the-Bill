package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.controller;

import org.springframework.web.bind.annotation.RestController;

import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateMemberInGroupPortInbound;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper.GroupMemberRestMapper;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.api.GroupMembersApi;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.GroupMemberRequest;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.GroupMemberResponse;

@RestController
public class GroupMemberController implements GroupMembersApi {

    private final CreateMemberInGroupPortInbound createMemberInGroupUseCase;
    private final GroupMemberRestMapper groupMemberRestMapper;

    public GroupMemberController(CreateMemberInGroupPortInbound createMemberInGroupUseCase,
            GroupMemberRestMapper groupMemberRestMapper) {
        this.createMemberInGroupUseCase = createMemberInGroupUseCase;
        this.groupMemberRestMapper = groupMemberRestMapper;
    }

    @Override
    public GroupMemberResponse createMemberInGroup(Long groupId, GroupMemberRequest groupMemberRequest) {
        GroupMember newMember = new GroupMember(null, groupMemberRequest.getName());

        GroupMember created = createMemberInGroupUseCase.create(groupId, newMember);

        return groupMemberRestMapper.domainToResponse(created);
    }

}
