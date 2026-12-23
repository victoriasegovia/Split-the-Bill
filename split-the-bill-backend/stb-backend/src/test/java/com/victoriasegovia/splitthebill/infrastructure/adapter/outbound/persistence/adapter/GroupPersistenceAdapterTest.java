package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.adapter;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupEntity;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.mapper.GroupExpensePersistenceMapper;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.mapper.GroupMemberPersistenceMapper;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.mapper.GroupPersistenceMapper;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.repository.JpaGroupRepository;

class GroupPersistenceAdapterTest {

    private static final GroupEntity ENTITY = new GroupEntity(1L, "Viaje", List.of(), List.of());
    private static final Group GROUP = new Group(1L, "Viaje", List.of(), List.of());

    private JpaGroupRepository jpaGroupRepository;
    private GroupPersistenceAdapter adapter;

    @BeforeEach
    void setUp() {
        jpaGroupRepository = mock(JpaGroupRepository.class);
        GroupPersistenceMapper mapper = new GroupPersistenceMapper(
                new GroupMemberPersistenceMapper(), new GroupExpensePersistenceMapper());

        adapter = new GroupPersistenceAdapter(jpaGroupRepository, mapper);
    }

    @Test
    void save_ShouldSaveEntityAndReturnDomain() {

        when(jpaGroupRepository.save(any(GroupEntity.class))).thenReturn(ENTITY);

        assertEquals(GROUP, adapter.save(new Group(null, "Viaje", List.of(), List.of())));
    }

    @Test
    void findById_ShouldReturnGroupWhenExists() {

        when(jpaGroupRepository.findById(1L)).thenReturn(Optional.of(ENTITY));

        assertEquals(Optional.of(GROUP), adapter.findById(1L));
    }

    @Test
    void findById_ShouldReturnEmptyWhenNotExists() {

        when(jpaGroupRepository.findById(1L)).thenReturn(Optional.empty());

        assertTrue(adapter.findById(1L).isEmpty());
    }

    @Test
    void findAll_ShouldReturnAllGroups() {

        when(jpaGroupRepository.findAll()).thenReturn(List.of(ENTITY));

        assertEquals(List.of(GROUP), adapter.findAll());
    }
}
