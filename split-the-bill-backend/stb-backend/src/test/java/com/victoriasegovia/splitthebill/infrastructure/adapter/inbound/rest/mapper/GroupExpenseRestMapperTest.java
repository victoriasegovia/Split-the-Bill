package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupExpenseResponse;

class GroupExpenseRestMapperTest {

    private static final GroupExpense EXPENSE = new GroupExpense(100L, "Cena", new GroupMember(10L, "Marta"), 50.0);

    private final GroupExpenseRestMapper mapper = new GroupExpenseRestMapper();

    @Test
    void domainToResponse_ShouldMapFieldsWithPayerIdAndGroupId() {

        GroupExpenseResponse result = mapper.domainToResponse(EXPENSE, 1L);

        assertEquals(new GroupExpenseResponse(100L, "Cena", 10L, 1L, 50.0), result);
    }

    @Test
    void domainToResponse_ShouldThrowWhenExpenseIsNull() {
        assertThrows(NullPointerException.class, () -> mapper.domainToResponse(null, 1L));
    }

    @Test
    void domainToResponse_ShouldThrowWhenGroupIdIsNull() {
        assertThrows(NullPointerException.class, () -> mapper.domainToResponse(EXPENSE, null));
    }
}
