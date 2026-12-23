package com.victoriasegovia.splitthebill.domain.port.inbound;

import java.util.List;

import com.victoriasegovia.splitthebill.domain.model.Group;

public interface GetAllGroupsPortInbound {
    List<Group> get();
}
