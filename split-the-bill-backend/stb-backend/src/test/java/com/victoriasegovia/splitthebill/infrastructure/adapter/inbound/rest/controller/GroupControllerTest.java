package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.PageResult;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateGroupPortInbound;
import com.victoriasegovia.splitthebill.domain.port.inbound.GetAllGroupsPortInbound;
import com.victoriasegovia.splitthebill.domain.port.inbound.GetGroupByIdPortInbound;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper.GroupRestMapper;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.GroupPageResponse;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.GroupRequest;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.GroupResponse;

class GroupControllerTest {

    private static final Long GROUP_ID = 1L;
    private static final String GROUP_NAME = "Trip";
    private static final int PAGE = 0;
    private static final int SIZE = 20;
    private static final GroupRequest GROUP_REQUEST = new GroupRequest(GROUP_NAME);
    private static final Group GROUP = new Group(GROUP_ID, GROUP_NAME, List.of(), List.of());
    private static final GroupResponse GROUP_RESPONSE = new GroupResponse(GROUP_ID, GROUP_NAME, List.of());
    private static final PageResult<Group> GROUP_PAGE = new PageResult<>(List.of(GROUP), PAGE, SIZE, 1);
    private static final GroupPageResponse GROUP_PAGE_RESPONSE = new GroupPageResponse(List.of(GROUP_RESPONSE), PAGE, SIZE, 1L, 1);

    private final CreateGroupPortInbound createGroupUseCase = mock(CreateGroupPortInbound.class);
    private final GetAllGroupsPortInbound getAllGroupsUseCase = mock(GetAllGroupsPortInbound.class);
    private final GetGroupByIdPortInbound getGroupByIdUseCase = mock(GetGroupByIdPortInbound.class);
    private final GroupRestMapper groupRestMapper = mock(GroupRestMapper.class);
    private final GroupController groupController = new GroupController(createGroupUseCase, getAllGroupsUseCase,
            getGroupByIdUseCase, groupRestMapper);

    @Test
    void createGroup_ShouldSucceed_ReturnCreatedGroup() {

        when(createGroupUseCase.create(GROUP_NAME)).thenReturn(GROUP);
        when(groupRestMapper.domainToResponse(GROUP)).thenReturn(GROUP_RESPONSE);

        assertEquals(GROUP_RESPONSE, groupController.createGroup(GROUP_REQUEST));
    }

    @Test
    void listGroups_ShouldSucceed_ReturnPageOfGroups() {

        when(getAllGroupsUseCase.get(PAGE, SIZE)).thenReturn(GROUP_PAGE);
        when(groupRestMapper.domainToPageResponse(GROUP_PAGE)).thenReturn(GROUP_PAGE_RESPONSE);

        assertEquals(GROUP_PAGE_RESPONSE, groupController.listGroups(PAGE, SIZE));
    }

    @Test
    void getGroupById_ShouldSucceed_ReturnGroup() {

        when(getGroupByIdUseCase.get(GROUP_ID)).thenReturn(GROUP);
        when(groupRestMapper.domainToResponse(GROUP)).thenReturn(GROUP_RESPONSE);

        assertEquals(GROUP_RESPONSE, groupController.getGroupById(GROUP_ID));
    }

    @Test
    void getGroupById_ShouldNotSucceed_ThrowGroupNotFoundException() {

        when(getGroupByIdUseCase.get(GROUP_ID)).thenThrow(new GroupNotFoundException(GROUP_ID));

        assertThrows(GroupNotFoundException.class, () -> groupController.getGroupById(GROUP_ID));
    }
}
