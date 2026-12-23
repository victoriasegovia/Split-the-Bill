package com.victoriasegovia.splitthebill.application.usecases;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.exception.MemberNotFoundInGroupException;
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

class CreateExpenseInGroupUseCaseTest {

    private static final GroupMember MARTA = new GroupMember(1L, "Marta");
    private static final GroupExpense NEW_EXPENSE = new GroupExpense(null, "Cena", MARTA, 50.0);

    private GroupPortOutbound groupRepository;
    private CreateExpenseInGroupUseCase useCase;

    @BeforeEach
    void setUp() {
        groupRepository = mock(GroupPortOutbound.class);
        useCase = new CreateExpenseInGroupUseCase(groupRepository);
    }

    @Test
    void create_ShouldAddExpenseAndReturnSavedExpense() {

        GroupExpense savedExpense = new GroupExpense(10L, "Cena", MARTA, 50.0);
        when(groupRepository.findById(1L)).thenReturn(Optional.of(new Group(1L, "Viaje", List.of(MARTA), List.of())));
        when(groupRepository.save(any(Group.class)))
                .thenReturn(new Group(1L, "Viaje", List.of(MARTA), List.of(savedExpense)));

        GroupExpense result = useCase.create(1L, NEW_EXPENSE);

        ArgumentCaptor<Group> captor = ArgumentCaptor.forClass(Group.class);
        verify(groupRepository).save(captor.capture());
        assertAll(
                () -> assertEquals(savedExpense, result),
                () -> assertEquals(List.of(NEW_EXPENSE), captor.getValue().expenses()));
    }

    @Test
    void create_ShouldThrowWhenGroupDoesNotExist() {

        when(groupRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(GroupNotFoundException.class, () -> useCase.create(1L, NEW_EXPENSE));
        verify(groupRepository, never()).save(any());
    }

    @Test
    void create_ShouldNotSaveWhenPayerIsNotAMember() {

        when(groupRepository.findById(1L)).thenReturn(Optional.of(new Group(1L, "Viaje", List.of(), List.of())));

        assertThrows(MemberNotFoundInGroupException.class, () -> useCase.create(1L, NEW_EXPENSE));
        verify(groupRepository, never()).save(any());
    }
}
