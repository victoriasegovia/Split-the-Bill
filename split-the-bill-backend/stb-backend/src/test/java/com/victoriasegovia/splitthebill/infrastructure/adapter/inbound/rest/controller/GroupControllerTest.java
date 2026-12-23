package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateGroupPortInbound;
import com.victoriasegovia.splitthebill.domain.port.inbound.GetAllGroupsPortInbound;
import com.victoriasegovia.splitthebill.domain.port.inbound.GetGroupByIdPortInbound;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.request.GroupRequest;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupResponse;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper.GroupRestMapper;

class GroupControllerTest {

    private static final Long GROUP_ID = 1L;
    private static final String GROUP_NAME = "Viaje";
    private static final GroupRequest GROUP_REQUEST = new GroupRequest(GROUP_NAME);
    private static final Group GROUP = new Group(GROUP_ID, GROUP_NAME, List.of(), List.of());
    private static final GroupResponse GROUP_RESPONSE = new GroupResponse(GROUP_ID, GROUP_NAME, List.of());

    private final CreateGroupPortInbound createGroupUseCase = mock(CreateGroupPortInbound.class);
    private final GetAllGroupsPortInbound getAllGroupsUseCase = mock(GetAllGroupsPortInbound.class);
    private final GetGroupByIdPortInbound getGroupByIdUseCase = mock(GetGroupByIdPortInbound.class);
    private final GroupRestMapper groupRestMapper = mock(GroupRestMapper.class);
    private final GroupController groupController = new GroupController(createGroupUseCase, getAllGroupsUseCase,
            getGroupByIdUseCase, groupRestMapper);

    @Test
    void create_ShouldSucceed_ReturnCreatedGroup() {

        when(createGroupUseCase.create(GROUP_NAME)).thenReturn(GROUP);
        when(groupRestMapper.domainToResponse(GROUP)).thenReturn(GROUP_RESPONSE);

        assertEquals(ResponseEntity.status(HttpStatus.CREATED).body(GROUP_RESPONSE), groupController.create(GROUP_REQUEST));
    }

    @Test
    void getAll_ShouldSucceed_ReturnAllGroups() {

        when(getAllGroupsUseCase.get()).thenReturn(List.of(GROUP));
        when(groupRestMapper.domainToResponse(GROUP)).thenReturn(GROUP_RESPONSE);

        assertEquals(ResponseEntity.ok(List.of(GROUP_RESPONSE)), groupController.getAll());
    }

    @Test
    void getById_ShouldSucceed_ReturnGroup() {

        when(getGroupByIdUseCase.get(GROUP_ID)).thenReturn(GROUP);
        when(groupRestMapper.domainToResponse(GROUP)).thenReturn(GROUP_RESPONSE);

        assertEquals(ResponseEntity.ok(GROUP_RESPONSE), groupController.getById(GROUP_ID));
    }

    @Test
    void getById_ShouldNotSucceed_ThrowGroupNotFoundException() {

        when(getGroupByIdUseCase.get(GROUP_ID)).thenThrow(new GroupNotFoundException(GROUP_ID));

        assertThrows(GroupNotFoundException.class, () -> groupController.getById(GROUP_ID));
    }
}
