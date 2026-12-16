package com.victoriasegovia.splitthebill.application.mapper;

import com.victoriasegovia.splitthebill.application.dto.ExpenseDTO;
import com.victoriasegovia.splitthebill.domain.model.Expense;

public class ExpenseDTOMapper {
    
    private ExpenseDTOMapper() {
    }

    public static ExpenseDTO domainToDTO(Expense expense) {
        return new ExpenseDTO(
                expense.expenseId(),
                expense.title(),
                expense.payerId(),
                expense.groupId(),
                expense.totalAmount());
    }
    
}
