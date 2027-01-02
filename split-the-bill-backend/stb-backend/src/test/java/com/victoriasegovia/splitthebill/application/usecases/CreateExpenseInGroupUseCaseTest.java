package com.victoriasegovia.splitthebill.application.usecases;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.exception.ExpenseNotFoundInGroupException;
import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.exception.MemberNotFoundInGroupException;
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

class CreateExpenseInGroupUseCaseTest {

    private static final Long GROUP_ID = 1L;
    private static final String GROUP_NAME = "Viaje";
    private static final GroupMember MARTA = new GroupMember(1L, "Marta");
    private static final GroupExpense NEW_EXPENSE = new GroupExpense(null, "Cena", MARTA, 50.0);
    private static final GroupExpense SAVED_EXPENSE = new GroupExpense(10L, "Cena", MARTA, 50.0);
    private static final GroupExpense PREVIOUS_EXPENSE = new GroupExpense(5L, "Taxi", MARTA, 20.0);

    private static final Group GROUP = new Group(GROUP_ID, GROUP_NAME, List.of(MARTA), List.of());
    private static final Group GROUP_WITH_NEW_EXPENSE = new Group(GROUP_ID, GROUP_NAME, List.of(MARTA), List.of(NEW_EXPENSE));
    private static final Group SAVED_GROUP = new Group(GROUP_ID, GROUP_NAME, List.of(MARTA), List.of(SAVED_EXPENSE));
    private static final Group GROUP_WITHOUT_MEMBERS = new Group(GROUP_ID, GROUP_NAME, List.of(), List.of());
    private static final Group GROUP_WITH_PREVIOUS_EXPENSE = new Group(GROUP_ID, GROUP_NAME, List.of(MARTA), List.of(PREVIOUS_EXPENSE));
    private static final Group GROUP_WITH_PREVIOUS_AND_NEW_EXPENSE = new Group(GROUP_ID, GROUP_NAME, List.of(MARTA), List.of(PREVIOUS_EXPENSE, NEW_EXPENSE));
    private static final Group SAVED_GROUP_WITH_PREVIOUS_EXPENSE = new Group(GROUP_ID, GROUP_NAME, List.of(MARTA), List.of(PREVIOUS_EXPENSE, SAVED_EXPENSE));

    private final GroupPortOutbound groupRepository = mock(GroupPortOutbound.class);
    private final CreateExpenseInGroupUseCase createExpenseInGroupUseCase = new CreateExpenseInGroupUseCase(groupRepository);

    @Test
    void create_ShouldSucceed_ReturnSavedExpense() {

        when(groupRepository.findById(GROUP_ID)).thenReturn(Optional.of(GROUP));
        when(groupRepository.save(GROUP_WITH_NEW_EXPENSE)).thenReturn(SAVED_GROUP);

        assertEquals(SAVED_EXPENSE, createExpenseInGroupUseCase.create(GROUP_ID, NEW_EXPENSE));
    }

    @Test
    void create_ShouldSucceed_ReturnNewExpenseWhenGroupHasPreviousExpenses() {

        when(groupRepository.findById(GROUP_ID)).thenReturn(Optional.of(GROUP_WITH_PREVIOUS_EXPENSE));
        when(groupRepository.save(GROUP_WITH_PREVIOUS_AND_NEW_EXPENSE)).thenReturn(SAVED_GROUP_WITH_PREVIOUS_EXPENSE);

        assertEquals(SAVED_EXPENSE, createExpenseInGroupUseCase.create(GROUP_ID, NEW_EXPENSE));
    }

    @Test
    void create_ShouldNotSucceed_ThrowExpenseNotFoundInGroupException() {

        when(groupRepository.findById(GROUP_ID)).thenReturn(Optional.of(GROUP));
        when(groupRepository.save(GROUP_WITH_NEW_EXPENSE)).thenReturn(GROUP);

        assertThrows(ExpenseNotFoundInGroupException.class, () -> createExpenseInGroupUseCase.create(GROUP_ID, NEW_EXPENSE));
    }

    @Test
    void create_ShouldNotSucceed_ThrowGroupNotFoundException() {

        when(groupRepository.findById(GROUP_ID)).thenReturn(Optional.empty());

        assertThrows(GroupNotFoundException.class, () -> createExpenseInGroupUseCase.create(GROUP_ID, NEW_EXPENSE));
        verify(groupRepository, never()).save(any());
    }

    @Test
    void create_ShouldNotSucceed_ThrowMemberNotFoundInGroupException() {

        when(groupRepository.findById(GROUP_ID)).thenReturn(Optional.of(GROUP_WITHOUT_MEMBERS));

        assertThrows(MemberNotFoundInGroupException.class, () -> createExpenseInGroupUseCase.create(GROUP_ID, NEW_EXPENSE));
        verify(groupRepository, never()).save(any());
    }
}
