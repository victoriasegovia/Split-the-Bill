package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.controller;

import org.springframework.web.bind.annotation.RestController;

import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateExpenseInGroupPortInbound;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper.GroupExpenseRestMapper;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.api.GroupExpensesApi;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.GroupExpenseRequest;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.GroupExpenseResponse;

@RestController
public class GroupExpenseController implements GroupExpensesApi {

    private final CreateExpenseInGroupPortInbound createExpenseInGroupUseCase;
    private final GroupExpenseRestMapper groupExpenseRestMapper;

    public GroupExpenseController(CreateExpenseInGroupPortInbound createExpenseInGroupUseCase,
            GroupExpenseRestMapper groupExpenseRestMapper) {
        this.createExpenseInGroupUseCase = createExpenseInGroupUseCase;
        this.groupExpenseRestMapper = groupExpenseRestMapper;
    }

    @Override
    public GroupExpenseResponse createExpenseInGroup(Long groupId, GroupExpenseRequest groupExpenseRequest) {
        GroupMember payer = new GroupMember(groupExpenseRequest.getPayer().getMemberId(),
                groupExpenseRequest.getPayer().getName());
        GroupExpense newExpense = new GroupExpense(null, groupExpenseRequest.getTitle(), payer,
                groupExpenseRequest.getTotalAmount());

        GroupExpense created = createExpenseInGroupUseCase.create(groupId, newExpense);

        return groupExpenseRestMapper.domainToResponse(created, groupId);
    }

}
