package com.victoriasegovia.splitthebill.domain.port.in;

import com.victoriasegovia.splitthebill.application.dto.ExpenseDTO;

public interface CreateExpensePortInbound {
    ExpenseDTO execute(ExpenseDTO expenseDTO);
}
