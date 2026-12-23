package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.mapper;

import org.springframework.stereotype.Component;

import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupMemberEntity;

@Component
public class GroupMemberPersistenceMapper {

    public GroupMemberEntity domainToEntity(GroupMember member, Long groupId) {
        return new GroupMemberEntity(member.memberId(), groupId, member.name());
    }

    public GroupMember entityToDomain(GroupMemberEntity entity) {
        return new GroupMember(entity.getId(), entity.getName());
    }
}
