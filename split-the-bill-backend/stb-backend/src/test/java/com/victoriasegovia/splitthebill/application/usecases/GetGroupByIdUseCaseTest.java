package com.victoriasegovia.splitthebill.application.usecases;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

class GetGroupByIdUseCaseTest {

    private GroupPortOutbound groupRepository;
    private GetGroupByIdUseCase useCase;

    @BeforeEach
    void setUp() {
        groupRepository = mock(GroupPortOutbound.class);
        useCase = new GetGroupByIdUseCase(groupRepository);
    }

    @Test
    void get_ShouldReturnGroup() {

        Group group = new Group(1L, "Viaje", List.of(), List.of());
        when(groupRepository.findById(1L)).thenReturn(Optional.of(group));

        assertEquals(group, useCase.get(1L));
    }

    @Test
    void get_ShouldThrowWhenGroupDoesNotExist() {

        when(groupRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(GroupNotFoundException.class, () -> useCase.get(1L));
    }

    @Test
    void get_ShouldThrowWhenIdIsNull() {
        assertThrows(NullPointerException.class, () -> useCase.get(null));
    }
}
