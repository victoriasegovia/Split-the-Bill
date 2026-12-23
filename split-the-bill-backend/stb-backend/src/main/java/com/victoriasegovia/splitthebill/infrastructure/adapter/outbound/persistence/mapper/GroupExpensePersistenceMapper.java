package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.mapper;

import org.springframework.stereotype.Component;

import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupExpenseEntity;

@Component
public class GroupExpensePersistenceMapper {

    public GroupExpenseEntity domainToEntity(GroupExpense expense, Long groupId) {
        return new GroupExpenseEntity(
                expense.expenseId(),
                groupId,
                expense.title(),
                expense.payer().memberId(),
                expense.totalAmount());
    }

    public GroupExpense entityToDomain(GroupExpenseEntity entity, GroupMember payer) {
        return new GroupExpense(entity.getId(), entity.getTitle(), payer, entity.getTotalAmount());
    }
}
