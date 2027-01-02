package com.victoriasegovia.splitthebill.application.usecases;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.PageResult;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

class GetAllGroupsUseCaseTest {

    private static final int PAGE = 0;
    private static final int SIZE = 20;
    private static final PageResult<Group> GROUPS = new PageResult<>(
            List.of(new Group(1L, "Trip", List.of(), List.of())), PAGE, SIZE, 1);

    private final GroupPortOutbound groupRepository = mock(GroupPortOutbound.class);
    private final GetAllGroupsUseCase getAllGroupsUseCase = new GetAllGroupsUseCase(groupRepository);

    @Test
    void get_ShouldSucceed_ReturnPageOfGroups() {

        when(groupRepository.findAll(PAGE, SIZE)).thenReturn(GROUPS);

        assertEquals(GROUPS, getAllGroupsUseCase.get(PAGE, SIZE));
    }
}
