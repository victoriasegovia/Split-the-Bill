package com.victoriasegovia.splitthebill.application.usecases;

import java.util.List;

import org.springframework.stereotype.Service;

import com.victoriasegovia.splitthebill.domain.model.User;
import com.victoriasegovia.splitthebill.domain.port.in.ListGroupMembersPortInbound;
import com.victoriasegovia.splitthebill.domain.port.out.GroupPortOut;

@Service
public class ListGroupMembersUseCase implements ListGroupMembersPortInbound {

    private final GroupPortOut groupRepository;

    public ListGroupMembersUseCase(GroupPortOut groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    public List<String> execute(Long groupId) {
        return groupRepository.findUsersByGroupId(groupId).stream()
                .map(User::name)
                .toList();
    }
}
