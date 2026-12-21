package com.victoriasegovia.splitthebill.domain.port.in;

import java.util.List;

import com.victoriasegovia.splitthebill.application.dto.ExpenseDTO;

public interface ListExpensesInGroupPortInbound {
    List<ExpenseDTO> execute(Long groupId);
}
