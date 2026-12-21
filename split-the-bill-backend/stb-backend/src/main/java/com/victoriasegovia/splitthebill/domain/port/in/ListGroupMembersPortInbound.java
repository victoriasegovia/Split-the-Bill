package com.victoriasegovia.splitthebill.domain.port.in;

import java.util.List;

public interface ListGroupMembersPortInbound {
    List<String> execute(Long groupId);
}
