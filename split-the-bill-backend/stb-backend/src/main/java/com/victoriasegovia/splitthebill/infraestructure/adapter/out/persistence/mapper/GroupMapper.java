package com.victoriasegovia.splitthebill.infraestructure.adapter.out.persistence.mapper;

import java.util.HashSet;
import java.util.Optional;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.infraestructure.adapter.out.persistence.entity.UserEntity;
import com.victoriasegovia.splitthebill.infraestructure.adapter.out.persistence.entity.ExpenseEntity;
import com.victoriasegovia.splitthebill.infraestructure.adapter.out.persistence.entity.GroupEntity;

public final class GroupMapper {

    private GroupMapper() {
    }

    public static Group entityToDomain(GroupEntity entity) {
        return new Group(
                entity.getId(),
                entity.getName(),
                Optional.ofNullable(entity.getMembers())
                        .map(members -> MapperUtils.entitiesToIdSet(members, UserEntity::getId))
                        .orElseGet(HashSet::new),
                Optional.ofNullable(entity.getExpenses())
                        .map(expenses -> MapperUtils.entitiesToIdSet(expenses, ExpenseEntity::getId))
                        .orElseGet(HashSet::new)
        );
    }

    public static GroupEntity domainToEntity(Group group) {
        return new GroupEntity(
                group.groupId(),
                group.name(),
                MapperUtils.idsToEntityProxySet(group.memberIds(), UserEntity::createProxy),
                MapperUtils.idsToEntityProxySet(group.expenseIds(), ExpenseEntity::createProxy)
        );
    }

}
