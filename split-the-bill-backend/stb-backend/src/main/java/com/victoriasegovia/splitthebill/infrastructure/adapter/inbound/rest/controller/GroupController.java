package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.controller;

import org.springframework.web.bind.annotation.RestController;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.PageResult;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateGroupPortInbound;
import com.victoriasegovia.splitthebill.domain.port.inbound.GetAllGroupsPortInbound;
import com.victoriasegovia.splitthebill.domain.port.inbound.GetGroupByIdPortInbound;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper.GroupRestMapper;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.api.GroupsApi;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.GroupPageResponse;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.GroupRequest;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.GroupResponse;

@RestController
public class GroupController implements GroupsApi {

    private final CreateGroupPortInbound createGroupUseCase;
    private final GetAllGroupsPortInbound getAllGroupsUseCase;
    private final GetGroupByIdPortInbound getGroupByIdUseCase;
    private final GroupRestMapper groupRestMapper;

    public GroupController(CreateGroupPortInbound createGroupUseCase,
            GetAllGroupsPortInbound getAllGroupsUseCase,
            GetGroupByIdPortInbound getGroupByIdUseCase,
            GroupRestMapper groupRestMapper) {
        this.createGroupUseCase = createGroupUseCase;
        this.getAllGroupsUseCase = getAllGroupsUseCase;
        this.getGroupByIdUseCase = getGroupByIdUseCase;
        this.groupRestMapper = groupRestMapper;
    }

    @Override
    public GroupResponse createGroup(GroupRequest groupRequest) {
        Group created = createGroupUseCase.create(groupRequest.getName());

        return groupRestMapper.domainToResponse(created);
    }

    @Override
    public GroupPageResponse listGroups(Integer page, Integer size) {
        PageResult<Group> groups = getAllGroupsUseCase.get(page, size);

        return groupRestMapper.domainToPageResponse(groups);
    }

    @Override
    public GroupResponse getGroupById(Long groupId) {
        Group group = getGroupByIdUseCase.get(groupId);

        return groupRestMapper.domainToResponse(group);
    }

}
