package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateGroupPortInbound;
import com.victoriasegovia.splitthebill.domain.port.inbound.GetAllGroupsPortInbound;
import com.victoriasegovia.splitthebill.domain.port.inbound.GetGroupByIdPortInbound;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.request.GroupRequest;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupResponse;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper.GroupRestMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1.0.0/groups")
public class GroupController {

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

    @PostMapping
    public ResponseEntity<GroupResponse> create(@Valid @RequestBody GroupRequest request) {
        Group created = createGroupUseCase.create(request.name());

        return ResponseEntity.status(HttpStatus.CREATED).body(groupRestMapper.domainToResponse(created));
    }

    @GetMapping
    public ResponseEntity<List<GroupResponse>> getAll() {
        List<GroupResponse> response = getAllGroupsUseCase.get().stream()
                .map(groupRestMapper::domainToResponse)
                .toList();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/{groupId}")
    public ResponseEntity<GroupResponse> getById(@PathVariable Long groupId) {
        Group group = getGroupByIdUseCase.get(groupId);

        return ResponseEntity.status(HttpStatus.OK).body(groupRestMapper.domainToResponse(group));
    }

}
