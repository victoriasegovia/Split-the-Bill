package com.victoriasegovia.splitthebill.infraestructure.adapter.out.persistence.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.victoriasegovia.splitthebill.infraestructure.adapter.out.persistence.entity.UserEntity;

public interface JpaUserRepository extends JpaRepository<UserEntity, Long> {
    List<UserEntity> findByGroups_Id(Long groupId);
    Optional<UserEntity> findByIdAndGroups_Id(Long id, Long groupId);
}
