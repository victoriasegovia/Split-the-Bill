package com.victoriasegovia.splitthebill.application.usecases;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

class GetGroupByIdUseCaseTest {

    private static final Long GROUP_ID = 1L;
    private static final Group GROUP = new Group(GROUP_ID, "Viaje", List.of(), List.of());

    private final GroupPortOutbound groupRepository = mock(GroupPortOutbound.class);
    private final GetGroupByIdUseCase getGroupByIdUseCase = new GetGroupByIdUseCase(groupRepository);

    @Test
    void get_ShouldSucceed_ReturnGroup() {

        when(groupRepository.findById(GROUP_ID)).thenReturn(Optional.of(GROUP));

        assertEquals(GROUP, getGroupByIdUseCase.get(GROUP_ID));
    }

    @Test
    void get_ShouldNotSucceed_ThrowGroupNotFoundException() {

        when(groupRepository.findById(GROUP_ID)).thenReturn(Optional.empty());

        assertThrows(GroupNotFoundException.class, () -> getGroupByIdUseCase.get(GROUP_ID));
    }

    @Test
    void get_ShouldNotSucceed_ThrowNullPointerException() {

        assertThrows(NullPointerException.class, () -> getGroupByIdUseCase.get(null));
    }
}
