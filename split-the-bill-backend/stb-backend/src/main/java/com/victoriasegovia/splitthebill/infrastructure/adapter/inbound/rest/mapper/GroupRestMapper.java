package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper;

import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Component;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.model.PageResult;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.GroupPageResponse;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.GroupResponse;

@Component
public class GroupRestMapper {

    private static final String GROUP_NOT_NULL = "Group cannot be null";
    private static final String PAGE_NOT_NULL = "Page cannot be null";

    public GroupResponse domainToResponse(Group group) {
        Objects.requireNonNull(group, GROUP_NOT_NULL);

        return new GroupResponse(
                group.groupId(),
                group.name(),
                group.members().stream().map(GroupMember::name).toList());
    }

    public GroupPageResponse domainToPageResponse(PageResult<Group> page) {
        Objects.requireNonNull(page, PAGE_NOT_NULL);

        List<GroupResponse> groups = page.items().stream()
                .map(this::domainToResponse)
                .toList();

        return new GroupPageResponse(groups, page.page(), page.size(), page.totalElements(), page.totalPages());
    }
}
