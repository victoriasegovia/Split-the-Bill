package com.victoriasegovia.splitthebill.domain.port.out;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface GroupPortOut {

    Group save(Group group);
    Optional<Group> findByName(String name);
    Optional<Group> findById(Long id);
    List<Group> findAll();
    List<User> findUsersByGroupId(Long groupId);
}
