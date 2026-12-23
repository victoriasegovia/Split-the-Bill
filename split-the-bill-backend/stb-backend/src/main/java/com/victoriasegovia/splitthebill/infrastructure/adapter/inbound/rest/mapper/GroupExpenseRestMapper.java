package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper;

import java.util.Objects;

import org.springframework.stereotype.Component;

import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupExpenseResponse;

@Component
public class GroupExpenseRestMapper {

    private static final String EXPENSE_NOT_NULL = "Expense cannot be null";
    private static final String GROUP_ID_NOT_NULL = "Group id cannot be null";

    public GroupExpenseResponse domainToResponse(GroupExpense expense, Long groupId) {
        Objects.requireNonNull(expense, EXPENSE_NOT_NULL);
        Objects.requireNonNull(groupId, GROUP_ID_NOT_NULL);

        return new GroupExpenseResponse(
                expense.expenseId(),
                expense.title(),
                expense.payer().memberId(),
                groupId,
                expense.totalAmount());
    }
}
