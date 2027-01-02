package com.victoriasegovia.splitthebill.domain.port.inbound;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.PageResult;

public interface GetAllGroupsPortInbound {
    PageResult<Group> get(int page, int size);
}
