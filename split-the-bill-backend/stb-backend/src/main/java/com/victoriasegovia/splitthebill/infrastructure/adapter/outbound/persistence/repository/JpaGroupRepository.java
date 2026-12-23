package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupEntity;

public interface JpaGroupRepository extends JpaRepository<GroupEntity, Long> {
}
