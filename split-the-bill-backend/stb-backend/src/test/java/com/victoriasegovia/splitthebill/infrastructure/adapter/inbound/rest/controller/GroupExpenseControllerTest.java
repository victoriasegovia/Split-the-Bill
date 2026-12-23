package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.controller;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.exception.MemberNotFoundInGroupException;
import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateExpenseInGroupPortInbound;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.request.GroupExpenseRequest;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.request.GroupMemberRequest;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupExpenseResponse;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper.GroupExpenseRestMapper;

class GroupExpenseControllerTest {

    private static final Long GROUP_ID = 1L;
    private static final Long PAYER_ID = 10L;
    private static final String PAYER_NAME = "Marta";
    private static final Long EXPENSE_ID = 100L;
    private static final String TITLE = "Cena";
    private static final double AMOUNT = 50.0;

    private static final GroupExpenseRequest EXPENSE_REQUEST = new GroupExpenseRequest(TITLE,
            new GroupMemberRequest(PAYER_ID, PAYER_NAME), AMOUNT);
    private static final GroupMember PAYER = new GroupMember(PAYER_ID, PAYER_NAME);
    private static final GroupExpense NEW_EXPENSE = new GroupExpense(null, TITLE, PAYER, AMOUNT);
    private static final GroupExpense CREATED_EXPENSE = new GroupExpense(EXPENSE_ID, TITLE, PAYER, AMOUNT);
    private static final GroupExpenseResponse EXPENSE_RESPONSE = new GroupExpenseResponse(EXPENSE_ID, TITLE, PAYER_ID,
            GROUP_ID, AMOUNT);

    private final CreateExpenseInGroupPortInbound createExpenseInGroupUseCase = mock(CreateExpenseInGroupPortInbound.class);
    private final GroupExpenseRestMapper groupExpenseRestMapper = mock(GroupExpenseRestMapper.class);
    private final GroupExpenseController groupExpenseController = new GroupExpenseController(createExpenseInGroupUseCase,
            groupExpenseRestMapper);

    @Test
    void createExpenseInGroup_ShouldSucceed_ReturnCreatedExpense() {

        when(createExpenseInGroupUseCase.create(GROUP_ID, NEW_EXPENSE)).thenReturn(CREATED_EXPENSE);
        when(groupExpenseRestMapper.domainToResponse(CREATED_EXPENSE, GROUP_ID)).thenReturn(EXPENSE_RESPONSE);

        assertEquals(ResponseEntity.status(HttpStatus.CREATED).body(EXPENSE_RESPONSE),
                groupExpenseController.createExpenseInGroup(GROUP_ID, EXPENSE_REQUEST));
    }

    @Test
    void createExpenseInGroup_ShouldNotSucceed_ThrowGroupNotFoundException() {

        when(createExpenseInGroupUseCase.create(GROUP_ID, NEW_EXPENSE)).thenThrow(new GroupNotFoundException(GROUP_ID));

        assertThrows(GroupNotFoundException.class,
                () -> groupExpenseController.createExpenseInGroup(GROUP_ID, EXPENSE_REQUEST));
    }

    @Test
    void createExpenseInGroup_ShouldNotSucceed_ThrowMemberNotFoundInGroupException() {

        when(createExpenseInGroupUseCase.create(GROUP_ID, NEW_EXPENSE))
                .thenThrow(new MemberNotFoundInGroupException(GROUP_ID));

        assertThrows(MemberNotFoundInGroupException.class,
                () -> groupExpenseController.createExpenseInGroup(GROUP_ID, EXPENSE_REQUEST));
    }
}
