package com.victoriasegovia.splitthebill.domain.port.in;

import com.victoriasegovia.splitthebill.application.dto.GroupDTO;
import java.util.List;

public interface ListGroupsPortInbound {
    List<GroupDTO> execute();
}
