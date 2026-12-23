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
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

class CreateMemberInGroupUseCaseTest {

    private static final GroupMember MARTA = new GroupMember(1L, "Marta");

    private GroupPortOutbound groupRepository;
    private CreateMemberInGroupUseCase useCase;

    @BeforeEach
    void setUp() {
        groupRepository = mock(GroupPortOutbound.class);
        useCase = new CreateMemberInGroupUseCase(groupRepository);
    }

    @Test
    void create_ShouldAddMemberAndReturnSavedMember() {

        GroupMember newMember = new GroupMember(null, "Umberto");
        GroupMember savedMember = new GroupMember(2L, "Umberto");
        when(groupRepository.findById(1L)).thenReturn(Optional.of(new Group(1L, "Viaje", List.of(MARTA), List.of())));
        when(groupRepository.save(any(Group.class)))
                .thenReturn(new Group(1L, "Viaje", List.of(MARTA, savedMember), List.of()));

        GroupMember result = useCase.create(1L, newMember);

        ArgumentCaptor<Group> captor = ArgumentCaptor.forClass(Group.class);
        verify(groupRepository).save(captor.capture());
        assertAll(
                () -> assertEquals(savedMember, result),
                () -> assertEquals(List.of(MARTA, newMember), captor.getValue().members()));
    }

    @Test
    void create_ShouldThrowWhenGroupDoesNotExist() {

        when(groupRepository.findById(1L)).thenReturn(Optional.empty());
        GroupMember newMember = new GroupMember(null, "Umberto");

        assertThrows(GroupNotFoundException.class, () -> useCase.create(1L, newMember));
        verify(groupRepository, never()).save(any());
    }
}
