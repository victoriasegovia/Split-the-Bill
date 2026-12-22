package com.victoriasegovia.splitthebill.application.usecases;

import java.util.List;

import org.springframework.stereotype.Service;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.port.inbound.GetAllGroupsPortInbound;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

@Service
public class GetAllGroupsUseCase implements GetAllGroupsPortInbound {

    private final GroupPortOutbound groupRepository;

    public GetAllGroupsUseCase(GroupPortOutbound groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    public List<Group> get() {
        return groupRepository.findAll();
    }

}
