package com.victoriasegovia.splitthebill.application.usecases;

import java.util.Objects;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.victoriasegovia.splitthebill.domain.exception.ExpenseNotFoundInGroupException;
import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateExpenseInGroupPortInbound;
import com.victoriasegovia.splitthebill.domain.port.outbound.GroupPortOutbound;

import jakarta.transaction.Transactional;

@Service
public class CreateExpenseInGroupUseCase implements CreateExpenseInGroupPortInbound {

    private final GroupPortOutbound groupRepository;

    private static final String EXPENSE_NOT_NULL = "Expense cannot be null";
    private static final String GROUP_ID_NOT_NULL = "Group id can not be null";
    private static final Logger logger = LoggerFactory.getLogger(CreateExpenseInGroupUseCase.class);

    public CreateExpenseInGroupUseCase(GroupPortOutbound groupRepository) {
        this.groupRepository = groupRepository;
    }

    @Override
    @Transactional
    public GroupExpense create(Long groupId, GroupExpense newExpense) {
        Objects.requireNonNull(groupId, GROUP_ID_NOT_NULL);
        Objects.requireNonNull(newExpense, EXPENSE_NOT_NULL);

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new GroupNotFoundException(groupId));

        logger.info("Saving updated group: " + group.groupId());
        Group updatedGroup = groupRepository.save(group.addExpense(newExpense));

        return getCreatedExpense(group, updatedGroup);
    }

    private GroupExpense getCreatedExpense(Group previousGroup, Group updatedGroup) {
        return updatedGroup.expenses().stream()
                .filter(expense -> !previousGroup.expenses().contains(expense))
                .findFirst()
                .orElseThrow(() -> new ExpenseNotFoundInGroupException(updatedGroup.groupId()));
    }
}
