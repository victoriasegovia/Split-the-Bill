package com.victoriasegovia.splitthebill.application.usecases;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.exception.MemberNotFoundInGroupException;
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateMemberInGroupPortInbound;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

import jakarta.transaction.Transactional;

@Service
public class CreateMemberInGroupUseCase implements CreateMemberInGroupPortInbound {

    private static final Logger logger = LoggerFactory.getLogger(CreateMemberInGroupUseCase.class);
    private static final String GROUP_ID_NOT_NULL = "Group id must not be null";
    private static final String MEMBER_NOT_NULL = "Member must not be null";

    private final GroupPortOutbound groupRepository;

    public CreateMemberInGroupUseCase(GroupPortOutbound groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    @Transactional
    public GroupMember create(Long groupId, GroupMember newMember) {
        Objects.requireNonNull(groupId, GROUP_ID_NOT_NULL);
        Objects.requireNonNull(newMember, MEMBER_NOT_NULL);

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new GroupNotFoundException(groupId));

        logger.info("Saving updated group: " + group.groupId());
        Group updatedGroup = groupRepository.save(group.addMember(newMember));

        return getCreatedMember(group, updatedGroup);
    }

    private GroupMember getCreatedMember(Group previousGroup, Group updatedGroup) {
        return updatedGroup.members().stream()
                .filter(member -> !previousGroup.members().contains(member))
                .findFirst()
                .orElseThrow(() -> new MemberNotFoundInGroupException(updatedGroup.groupId()));
    }
}
