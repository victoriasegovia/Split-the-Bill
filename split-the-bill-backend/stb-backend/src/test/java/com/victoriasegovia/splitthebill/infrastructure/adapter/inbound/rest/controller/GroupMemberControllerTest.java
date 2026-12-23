package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateMemberInGroupPortInbound;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.request.GroupMemberRequest;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupMemberResponse;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper.GroupMemberRestMapper;

class GroupMemberControllerTest {

    private static final Long GROUP_ID = 1L;
    private static final Long MEMBER_ID = 10L;
    private static final String MEMBER_NAME = "Marta";
    private static final GroupMemberRequest MEMBER_REQUEST = new GroupMemberRequest(null, MEMBER_NAME);
    private static final GroupMember NEW_MEMBER = new GroupMember(null, MEMBER_NAME);
    private static final GroupMember CREATED_MEMBER = new GroupMember(MEMBER_ID, MEMBER_NAME);
    private static final GroupMemberResponse MEMBER_RESPONSE = new GroupMemberResponse(MEMBER_ID, MEMBER_NAME);

    private final CreateMemberInGroupPortInbound createMemberInGroupUseCase = mock(CreateMemberInGroupPortInbound.class);
    private final GroupMemberRestMapper groupMemberRestMapper = mock(GroupMemberRestMapper.class);
    private final GroupMemberController groupMemberController = new GroupMemberController(createMemberInGroupUseCase,
            groupMemberRestMapper);

    @Test
    void createMemberInGroup_ShouldSucceed_ReturnCreatedMember() {

        when(createMemberInGroupUseCase.create(GROUP_ID, NEW_MEMBER)).thenReturn(CREATED_MEMBER);
        when(groupMemberRestMapper.domainToResponse(CREATED_MEMBER)).thenReturn(MEMBER_RESPONSE);

        assertEquals(ResponseEntity.status(HttpStatus.CREATED).body(MEMBER_RESPONSE),
                groupMemberController.createMemberInGroup(GROUP_ID, MEMBER_REQUEST));
    }

    @Test
    void createMemberInGroup_ShouldNotSucceed_ThrowGroupNotFoundException() {

        when(createMemberInGroupUseCase.create(GROUP_ID, NEW_MEMBER)).thenThrow(new GroupNotFoundException(GROUP_ID));

        assertThrows(GroupNotFoundException.class, () -> groupMemberController.createMemberInGroup(GROUP_ID, MEMBER_REQUEST));
    }
}
