package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.adapter;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.PageResult;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupEntity;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.mapper.GroupPersistenceMapper;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.repository.JpaGroupRepository;

@Repository
public class GroupPersistenceAdapter implements GroupPortOutbound {

    private static final String SORT_BY_ID = "id";

    private final JpaGroupRepository jpaGroupRepository;
    private final GroupPersistenceMapper groupPersistenceMapper;

    public GroupPersistenceAdapter(JpaGroupRepository jpaGroupRepository,
            GroupPersistenceMapper groupPersistenceMapper) {
        this.jpaGroupRepository = jpaGroupRepository;
        this.groupPersistenceMapper = groupPersistenceMapper;
    }

    @Override
    @Transactional
    public Group save(Group group) {
        GroupEntity groupEntity = groupPersistenceMapper.domainToEntity(group);
        GroupEntity savedEntity = jpaGroupRepository.save(groupEntity);

        return groupPersistenceMapper.entityToDomain(savedEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Group> findById(Long groupId) {
        return jpaGroupRepository.findById(groupId)
                .map(groupPersistenceMapper::entityToDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<Group> findAll(int page, int size) {
        Page<GroupEntity> entities = jpaGroupRepository.findAll(PageRequest.of(page, size, Sort.by(SORT_BY_ID)));

        List<Group> groups = entities.getContent().stream()
                .map(groupPersistenceMapper::entityToDomain)
                .toList();

        return new PageResult<>(groups, page, size, entities.getTotalElements());
    }
}
