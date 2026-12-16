package com.victoriasegovia.splitthebill.domain.port.out;

import java.util.List;
import java.util.Optional;

import com.victoriasegovia.splitthebill.domain.model.Expense;

public interface ExpensePortOut {
    Expense save(Expense expense);
    List<Expense> findAllByGroupId(Long groupId);
    Optional<Expense> findById(Long expenseId);
}
