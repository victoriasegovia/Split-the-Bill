package com.victoriasegovia.splitthebill.domain.port.in;

public interface AddExpenseToGroupPortInbound {
    void execute(Long expenseId, Long groupId);
}
