package com.victoriasegovia.splitthebill.application.port.in;

import java.util.List;

import com.victoriasegovia.splitthebill.application.dto.ExpenseDTO;

public interface ExpensePortIn {
    
    ExpenseDTO createExpenseUseCase(ExpenseDTO expenseDTO);
    List<ExpenseDTO> listExpensesInGroupUseCase(Long groupId);
    void addExpenseToGroupUseCase(Long expenseId, Long groupId);

}
