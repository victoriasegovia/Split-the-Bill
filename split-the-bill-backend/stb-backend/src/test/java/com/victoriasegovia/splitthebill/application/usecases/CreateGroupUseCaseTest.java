package com.victoriasegovia.splitthebill.application.usecases;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

class CreateGroupUseCaseTest {

    private GroupPortOutbound groupRepository;
    private CreateGroupUseCase useCase;

    @BeforeEach
    void setUp() {
        groupRepository = mock(GroupPortOutbound.class);
        useCase = new CreateGroupUseCase(groupRepository);
    }

    @Test
    void create_ShouldSaveNewGroup() {

        Group saved = new Group(1L, "Viaje", List.of(), List.of());
        when(groupRepository.save(any(Group.class))).thenReturn(saved);

        Group result = useCase.create("Viaje");

        ArgumentCaptor<Group> captor = ArgumentCaptor.forClass(Group.class);
        verify(groupRepository).save(captor.capture());
        assertAll(
                () -> assertEquals(saved, result),
                () -> assertNull(captor.getValue().groupId()),
                () -> assertEquals("Viaje", captor.getValue().name()));
    }

    @Test
    void create_ShouldThrowWhenNameIsNull() {
        assertThrows(NullPointerException.class, () -> useCase.create(null));
        verify(groupRepository, never()).save(any());
    }
}
