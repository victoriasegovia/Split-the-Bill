package com.victoriasegovia.splitthebill.domain.port.inbound;

import com.victoriasegovia.splitthebill.domain.model.GroupExpense;

public interface CreateExpenseInGroupPortInbound {
    GroupExpense create(Long groupId, GroupExpense newExpense);
}
