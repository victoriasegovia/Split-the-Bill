package com.victoriasegovia.splitthebill.domain.port.outbound;

import java.util.List;
import java.util.Optional;

import com.victoriasegovia.splitthebill.domain.model.Group;

public interface GroupPortOutbound {
    Group save(Group group);
    Optional<Group> findById(Long groupId);
    List<Group> findAll();
}
