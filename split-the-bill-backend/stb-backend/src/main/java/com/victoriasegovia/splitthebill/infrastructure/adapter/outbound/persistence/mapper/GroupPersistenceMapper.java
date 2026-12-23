package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupEntity;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupExpenseEntity;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupMemberEntity;

@Component
public class GroupPersistenceMapper {

    private final GroupMemberPersistenceMapper groupMemberPersistenceMapper;
    private final GroupExpensePersistenceMapper groupExpensePersistenceMapper;

    public GroupPersistenceMapper(GroupMemberPersistenceMapper groupMemberPersistenceMapper,
            GroupExpensePersistenceMapper groupExpensePersistenceMapper) {
        this.groupMemberPersistenceMapper = groupMemberPersistenceMapper;
        this.groupExpensePersistenceMapper = groupExpensePersistenceMapper;
    }

    public Group entityToDomain(GroupEntity entity) {
        List<GroupMember> members = entity.getMembers().stream()
                .map(groupMemberPersistenceMapper::entityToDomain)
                .toList();

        Map<Long, GroupMember> membersById = members.stream()
                .collect(Collectors.toMap(GroupMember::memberId, Function.identity()));

        List<GroupExpense> expenses = entity.getExpenses().stream()
                .map(expense -> groupExpensePersistenceMapper.entityToDomain(expense, membersById.get(expense.getPayerId())))
                .toList();

        return new Group(entity.getId(), entity.getName(), members, expenses);
    }

    public GroupEntity domainToEntity(Group group) {
        List<GroupMemberEntity> members = new ArrayList<>(group.members().stream()
                .map(member -> groupMemberPersistenceMapper.domainToEntity(member, group.groupId()))
                .toList());

        List<GroupExpenseEntity> expenses = new ArrayList<>(group.expenses().stream()
                .map(expense -> groupExpensePersistenceMapper.domainToEntity(expense, group.groupId()))
                .toList());

        return new GroupEntity(group.groupId(), group.name(), members, expenses);
    }

}
