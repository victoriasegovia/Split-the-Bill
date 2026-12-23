package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper;

import java.util.Objects;

import org.springframework.stereotype.Component;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupResponse;

@Component
public class GroupRestMapper {

    private static final String GROUP_NOT_NULL = "Group cannot be null";

    public GroupResponse domainToResponse(Group group) {
        Objects.requireNonNull(group, GROUP_NOT_NULL);

        return new GroupResponse(
                group.groupId(),
                group.name(),
                group.members().stream().map(GroupMember::name).toList());
    }
}
