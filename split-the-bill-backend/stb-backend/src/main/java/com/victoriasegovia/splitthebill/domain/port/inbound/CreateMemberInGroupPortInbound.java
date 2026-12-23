package com.victoriasegovia.splitthebill.domain.port.inbound;

import com.victoriasegovia.splitthebill.domain.model.GroupMember;

public interface CreateMemberInGroupPortInbound {
    GroupMember create(Long groupId, GroupMember newMember);
}
