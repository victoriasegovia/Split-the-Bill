package com.victoriasegovia.splitthebill.application.usecases;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

class GetAllGroupsUseCaseTest {

    private static final List<Group> GROUPS = List.of(new Group(1L, "Viaje", List.of(), List.of()));

    private final GroupPortOutbound groupRepository = mock(GroupPortOutbound.class);
    private final GetAllGroupsUseCase getAllGroupsUseCase = new GetAllGroupsUseCase(groupRepository);

    @Test
    void get_ShouldSucceed_ReturnAllGroups() {

        when(groupRepository.findAll()).thenReturn(GROUPS);

        assertEquals(GROUPS, getAllGroupsUseCase.get());
    }
}
