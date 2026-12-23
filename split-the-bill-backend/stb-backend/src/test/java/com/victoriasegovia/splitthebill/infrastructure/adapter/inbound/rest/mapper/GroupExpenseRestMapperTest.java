package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupExpenseResponse;

class GroupExpenseRestMapperTest {

    private static final Long GROUP_ID = 1L;
    private static final Long PAYER_ID = 10L;
    private static final Long EXPENSE_ID = 100L;
    private static final String TITLE = "Cena";
    private static final double AMOUNT = 50.0;
    private static final GroupExpense EXPENSE = new GroupExpense(EXPENSE_ID, TITLE, new GroupMember(PAYER_ID, "Marta"), AMOUNT);
    private static final GroupExpenseResponse EXPENSE_RESPONSE = new GroupExpenseResponse(EXPENSE_ID, TITLE, PAYER_ID,
            GROUP_ID, AMOUNT);

    private final GroupExpenseRestMapper groupExpenseRestMapper = new GroupExpenseRestMapper();

    @Test
    void domainToResponse_ShouldSucceed_ReturnResponseWithPayerIdAndGroupId() {

        assertEquals(EXPENSE_RESPONSE, groupExpenseRestMapper.domainToResponse(EXPENSE, GROUP_ID));
    }

    @Test
    void domainToResponse_ShouldNotSucceed_ThrowNullPointerException() {

        assertAll(
                () -> assertThrows(NullPointerException.class, () -> groupExpenseRestMapper.domainToResponse(null, GROUP_ID)),
                () -> assertThrows(NullPointerException.class, () -> groupExpenseRestMapper.domainToResponse(EXPENSE, null)));
    }
}
