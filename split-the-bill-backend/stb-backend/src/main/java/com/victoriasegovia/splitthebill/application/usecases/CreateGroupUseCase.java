package com.victoriasegovia.splitthebill.application.usecases;

import java.util.List;
import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateGroupPortInbound;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

import jakarta.transaction.Transactional;

@Service
public class CreateGroupUseCase implements CreateGroupPortInbound {

    private static final String NAME_NOT_NULL = "Name cannot be null";

    private final GroupPortOutbound groupRepository;
    private static final Logger logger = LoggerFactory.getLogger(CreateGroupUseCase.class);

    public CreateGroupUseCase(GroupPortOutbound groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    @Transactional
    public Group create(String name) {
        Objects.requireNonNull(name, NAME_NOT_NULL);

        Group newGroup = new Group(null, name, List.of(), List.of());

        logger.info("Saving new group: " + newGroup.name());

        return groupRepository.save(newGroup);
    }

}
