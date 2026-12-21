package com.victoriasegovia.splitthebill.domain.port.in;

public interface AddUserToGroupPortInbound {
    void execute(Long userId, Long groupId);
}
