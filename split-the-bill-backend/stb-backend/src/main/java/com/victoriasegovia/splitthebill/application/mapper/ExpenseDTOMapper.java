package com.victoriasegovia.splitthebill.application.mapper;

import org.springframework.stereotype.Component;

import com.victoriasegovia.splitthebill.application.dto.ExpenseDTO;
import com.victoriasegovia.splitthebill.domain.model.Expense;

@Component
public class ExpenseDTOMapper {

    public ExpenseDTO domainToDTO(Expense expense) {
        return new ExpenseDTO(
                expense.expenseId(),
                expense.title(),
                expense.payerId(),
                expense.groupId(),
                expense.totalAmount());
    }
    
}
