package com.victoriasegovia.splitthebill.infraestructure.adapter.out.persistence.mapper;

import com.victoriasegovia.splitthebill.infraestructure.adapter.out.persistence.entity.GroupEntity;
import com.victoriasegovia.splitthebill.infraestructure.adapter.out.persistence.entity.ExpenseEntity;
import com.victoriasegovia.splitthebill.infraestructure.adapter.out.persistence.entity.UserEntity;

import com.victoriasegovia.splitthebill.domain.model.User;

public final class UserMapper {

    private UserMapper() {}

    public static UserEntity domainToEntity(User user) {
        return new UserEntity(
                user.userId(),
                user.name(),
                MapperUtils.idsToEntityProxySet(user.groupIds(), GroupEntity::createProxy),
                MapperUtils.idsToEntityProxySet(user.expenseIds(), ExpenseEntity::createProxy));
    }

    public static User entityToDomain(UserEntity entity) {
        return new User(
                entity.getId(),
                entity.getName(),
                MapperUtils.entitiesToIdSet(entity.getGroups(), GroupEntity::getId),
                MapperUtils.entitiesToIdSet(entity.getExpenses(), ExpenseEntity::getId));
    }
}
