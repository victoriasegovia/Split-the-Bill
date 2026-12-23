package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper;

import java.util.Objects;

import org.springframework.stereotype.Component;

import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupMemberResponse;

@Component
public class GroupMemberRestMapper {

    private static final String MEMBER_NOT_NULL = "Member cannot be null";

    public GroupMemberResponse domainToResponse(GroupMember member) {
        Objects.requireNonNull(member, MEMBER_NOT_NULL);

        return new GroupMemberResponse(
                member.memberId(),
                member.name());
    }
}
