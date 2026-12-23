package com.victoriasegovia.splitthebill.application.usecases;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

class CreateMemberInGroupUseCaseTest {

    private static final Long GROUP_ID = 1L;
    private static final String GROUP_NAME = "Viaje";
    private static final GroupMember MARTA = new GroupMember(1L, "Marta");
    private static final GroupMember NEW_MEMBER = new GroupMember(null, "Umberto");
    private static final GroupMember SAVED_MEMBER = new GroupMember(2L, "Umberto");

    private static final Group GROUP = new Group(GROUP_ID, GROUP_NAME, List.of(MARTA), List.of());
    private static final Group GROUP_WITH_NEW_MEMBER = new Group(GROUP_ID, GROUP_NAME, List.of(MARTA, NEW_MEMBER), List.of());
    private static final Group SAVED_GROUP = new Group(GROUP_ID, GROUP_NAME, List.of(MARTA, SAVED_MEMBER), List.of());

    private final GroupPortOutbound groupRepository = mock(GroupPortOutbound.class);
    private final CreateMemberInGroupUseCase createMemberInGroupUseCase = new CreateMemberInGroupUseCase(groupRepository);

    @Test
    void create_ShouldSucceed_ReturnSavedMember() {

        when(groupRepository.findById(GROUP_ID)).thenReturn(Optional.of(GROUP));
        when(groupRepository.save(GROUP_WITH_NEW_MEMBER)).thenReturn(SAVED_GROUP);

        assertEquals(SAVED_MEMBER, createMemberInGroupUseCase.create(GROUP_ID, NEW_MEMBER));
    }

    @Test
    void create_ShouldNotSucceed_ThrowGroupNotFoundException() {

        when(groupRepository.findById(GROUP_ID)).thenReturn(Optional.empty());

        assertThrows(GroupNotFoundException.class, () -> createMemberInGroupUseCase.create(GROUP_ID, NEW_MEMBER));
        verify(groupRepository, never()).save(any());
    }
}
