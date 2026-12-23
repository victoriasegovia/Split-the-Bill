package com.victoriasegovia.splitthebill.domain.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.victoriasegovia.splitthebill.domain.exception.MemberNotFoundInGroupException;

public record Group(
        Long groupId,
        String name,
        List<GroupMember> members,
        List<GroupExpense> expenses) {

    private static final String NAME_NOT_NULL = "Group name cannot be null";
    private static final String NAME_NOT_BLANK = "Group name cannot be blank";
    private static final String EXPENSE_NOT_NULL = "Expense cannot be null";
    private static final String MEMBER_NOT_NULL = "Member cannot be null";

    public Group{
        Objects.requireNonNull(name, NAME_NOT_NULL);
        
        if (name.isBlank()) {
            throw new IllegalArgumentException(NAME_NOT_BLANK);
        }

        name = name.trim();

        members = List.copyOf(Objects.requireNonNullElse(members, List.of()));
        expenses = List.copyOf(Objects.requireNonNullElse(expenses, List.of()));

    }

    public Group addMember(GroupMember newMember) {
        Objects.requireNonNull(newMember, MEMBER_NOT_NULL);
        
        List<GroupMember> newMembers = new ArrayList<>(members);
        newMembers.add(newMember);

        return new Group(groupId, name, newMembers, expenses);
    }

    public Group addExpense(GroupExpense expense) {
        Objects.requireNonNull(expense, EXPENSE_NOT_NULL);

        if (!members.contains(expense.payer())) {
            throw new MemberNotFoundInGroupException(groupId);
        }

        List<GroupExpense> newExpenses = new ArrayList<>(expenses);
        newExpenses.add(expense);

        return new Group(groupId, name, members, newExpenses);
    }

}
