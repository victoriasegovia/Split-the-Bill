package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.adapter;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.PageResult;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupEntity;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.mapper.GroupPersistenceMapper;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.repository.JpaGroupRepository;

class GroupPersistenceAdapterTest {

    private static final Long GROUP_ID = 1L;
    private static final int PAGE = 0;
    private static final int SIZE = 20;
    private static final PageRequest PAGE_REQUEST = PageRequest.of(PAGE, SIZE, Sort.by("id"));
    private static final String GROUP_NAME = "Viaje";
    private static final Group NEW_GROUP = new Group(null, GROUP_NAME, List.of(), List.of());
    private static final Group GROUP = new Group(GROUP_ID, GROUP_NAME, List.of(), List.of());
    private static final GroupEntity NEW_GROUP_ENTITY = new GroupEntity(null, GROUP_NAME, List.of(), List.of());
    private static final GroupEntity GROUP_ENTITY = new GroupEntity(GROUP_ID, GROUP_NAME, List.of(), List.of());

    private final JpaGroupRepository jpaGroupRepository = mock(JpaGroupRepository.class);
    private final GroupPersistenceMapper groupPersistenceMapper = mock(GroupPersistenceMapper.class);
    private final GroupPersistenceAdapter groupPersistenceAdapter = new GroupPersistenceAdapter(jpaGroupRepository,
            groupPersistenceMapper);

    @Test
    void save_ShouldSucceed_ReturnSavedGroup() {

        when(groupPersistenceMapper.domainToEntity(NEW_GROUP)).thenReturn(NEW_GROUP_ENTITY);
        when(jpaGroupRepository.save(NEW_GROUP_ENTITY)).thenReturn(GROUP_ENTITY);
        when(groupPersistenceMapper.entityToDomain(GROUP_ENTITY)).thenReturn(GROUP);

        assertEquals(GROUP, groupPersistenceAdapter.save(NEW_GROUP));
    }

    @Test
    void findById_ShouldSucceed_ReturnGroup() {

        when(jpaGroupRepository.findById(GROUP_ID)).thenReturn(Optional.of(GROUP_ENTITY));
        when(groupPersistenceMapper.entityToDomain(GROUP_ENTITY)).thenReturn(GROUP);

        assertEquals(Optional.of(GROUP), groupPersistenceAdapter.findById(GROUP_ID));
    }

    @Test
    void findById_ShouldNotSucceed_ReturnEmpty() {

        when(jpaGroupRepository.findById(GROUP_ID)).thenReturn(Optional.empty());

        assertEquals(Optional.empty(), groupPersistenceAdapter.findById(GROUP_ID));
    }

    @Test
    void findAll_ShouldSucceed_ReturnPageOfGroups() {

        when(jpaGroupRepository.findAll(PAGE_REQUEST)).thenReturn(new PageImpl<>(List.of(GROUP_ENTITY), PAGE_REQUEST, 1));
        when(groupPersistenceMapper.entityToDomain(GROUP_ENTITY)).thenReturn(GROUP);

        assertEquals(new PageResult<>(List.of(GROUP), PAGE, SIZE, 1), groupPersistenceAdapter.findAll(PAGE, SIZE));
    }
}
