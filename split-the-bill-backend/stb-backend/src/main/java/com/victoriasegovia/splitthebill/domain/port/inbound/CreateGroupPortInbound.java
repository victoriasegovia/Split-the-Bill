package com.victoriasegovia.splitthebill.domain.port.inbound;

import com.victoriasegovia.splitthebill.domain.model.Group;

public interface CreateGroupPortInbound {
    Group create(String name);
}
