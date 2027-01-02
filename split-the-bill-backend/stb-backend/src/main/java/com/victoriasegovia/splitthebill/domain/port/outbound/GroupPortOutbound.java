package com.victoriasegovia.splitthebill.domain.port.outbound;

import java.util.Optional;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.PageResult;

public interface GroupPortOutbound {
    Group save(Group group);
    Optional<Group> findById(Long groupId);
    PageResult<Group> findAll(int page, int size);
}
