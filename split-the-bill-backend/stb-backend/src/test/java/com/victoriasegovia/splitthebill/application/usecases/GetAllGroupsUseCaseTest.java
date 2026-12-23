package com.victoriasegovia.splitthebill.application.usecases;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

class GetAllGroupsUseCaseTest {

    @Test
    void get_ShouldReturnAllGroups() {

        GroupPortOutbound groupRepository = mock(GroupPortOutbound.class);
        List<Group> groups = List.of(new Group(1L, "Viaje", List.of(), List.of()));
        when(groupRepository.findAll()).thenReturn(groups);

        List<Group> result = new GetAllGroupsUseCase(groupRepository).get();

        assertEquals(groups, result);
    }
}
