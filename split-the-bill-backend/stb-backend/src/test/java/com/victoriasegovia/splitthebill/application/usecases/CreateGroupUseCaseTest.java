package com.victoriasegovia.splitthebill.application.usecases;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

class CreateGroupUseCaseTest {

    private static final String GROUP_NAME = "Viaje";
    private static final Group NEW_GROUP = new Group(null, GROUP_NAME, List.of(), List.of());
    private static final Group SAVED_GROUP = new Group(1L, GROUP_NAME, List.of(), List.of());

    private final GroupPortOutbound groupRepository = mock(GroupPortOutbound.class);
    private final CreateGroupUseCase createGroupUseCase = new CreateGroupUseCase(groupRepository);

    @Test
    void create_ShouldSucceed_ReturnSavedGroup() {

        when(groupRepository.save(NEW_GROUP)).thenReturn(SAVED_GROUP);

        assertEquals(SAVED_GROUP, createGroupUseCase.create(GROUP_NAME));
    }

    @Test
    void create_ShouldNotSucceed_ThrowNullPointerException() {

        assertThrows(NullPointerException.class, () -> createGroupUseCase.create(null));
        verify(groupRepository, never()).save(any());
    }
}
