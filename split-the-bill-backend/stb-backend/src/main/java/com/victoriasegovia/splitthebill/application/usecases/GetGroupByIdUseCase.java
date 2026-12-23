package com.victoriasegovia.splitthebill.application.usecases;

import java.util.Objects;

import org.springframework.stereotype.Service;

import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.port.inbound.GetGroupByIdPortInbound;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

@Service
public class GetGroupByIdUseCase implements GetGroupByIdPortInbound {

    private static final String ID_NOT_NULL = "Id cannot be null";

    private final GroupPortOutbound groupRepository;

    public GetGroupByIdUseCase(GroupPortOutbound groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    public Group get(Long groupId) {
        Objects.requireNonNull(groupId, ID_NOT_NULL);

        return groupRepository.findById(groupId)
                .orElseThrow(() -> new GroupNotFoundException(groupId));
    }
}
