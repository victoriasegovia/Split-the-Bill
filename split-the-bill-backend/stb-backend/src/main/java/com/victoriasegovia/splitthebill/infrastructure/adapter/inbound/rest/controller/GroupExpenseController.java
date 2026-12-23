package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateExpenseInGroupPortInbound;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.request.GroupExpenseRequest;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupExpenseResponse;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper.GroupExpenseRestMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1.0.0/groups/{groupId}/expenses")
public class GroupExpenseController {

    private final CreateExpenseInGroupPortInbound createExpenseInGroupUseCase;
    private final GroupExpenseRestMapper groupExpenseRestMapper;

    public GroupExpenseController(CreateExpenseInGroupPortInbound createExpenseInGroupUseCase,
            GroupExpenseRestMapper groupExpenseRestMapper) {
        this.createExpenseInGroupUseCase = createExpenseInGroupUseCase;
        this.groupExpenseRestMapper = groupExpenseRestMapper;
    }

    @PostMapping
    public ResponseEntity<GroupExpenseResponse> createExpenseInGroup(@PathVariable Long groupId,
            @Valid @RequestBody GroupExpenseRequest request) {
        GroupMember payer = new GroupMember(request.payer().userId(), request.payer().name());
        GroupExpense newExpense = new GroupExpense(null, request.title(), payer, request.totalAmount());

        GroupExpense created = createExpenseInGroupUseCase.create(groupId, newExpense);

        return ResponseEntity.status(HttpStatus.CREATED).body(groupExpenseRestMapper.domainToResponse(created, groupId));
    }

}
