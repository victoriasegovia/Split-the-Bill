package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateMemberInGroupPortInbound;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.request.GroupMemberRequest;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupMemberResponse;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper.GroupMemberRestMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1.0.0/groups/{groupId}/members")
public class GroupMemberController {

    private final CreateMemberInGroupPortInbound createMemberInGroupUseCase;
    private final GroupMemberRestMapper groupMemberRestMapper;

    public GroupMemberController(CreateMemberInGroupPortInbound createMemberInGroupUseCase,
            GroupMemberRestMapper groupMemberRestMapper) {
        this.createMemberInGroupUseCase = createMemberInGroupUseCase;
        this.groupMemberRestMapper = groupMemberRestMapper;
    }

    @PostMapping
    public ResponseEntity<GroupMemberResponse> createMemberInGroup(@PathVariable Long groupId,
            @Valid @RequestBody GroupMemberRequest request) {
        GroupMember created = createMemberInGroupUseCase.create(groupId, new GroupMember(null, request.name()));

        return ResponseEntity.status(HttpStatus.CREATED).body(groupMemberRestMapper.domainToResponse(created));
    }

}
