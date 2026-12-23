package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupExpenseEntity;

class GroupExpensePersistenceMapperTest {

    private static final Long GROUP_ID = 1L;
    private static final Long PAYER_ID = 10L;
    private static final Long EXPENSE_ID = 100L;
    private static final String TITLE = "Cena";
    private static final double AMOUNT = 50.0;
    private static final GroupMember PAYER = new GroupMember(PAYER_ID, "Marta");
    private static final GroupExpense EXPENSE = new GroupExpense(EXPENSE_ID, TITLE, PAYER, AMOUNT);
    private static final GroupExpenseEntity EXPENSE_ENTITY = new GroupExpenseEntity(EXPENSE_ID, GROUP_ID, TITLE, PAYER_ID, AMOUNT);

    private final GroupExpensePersistenceMapper groupExpensePersistenceMapper = new GroupExpensePersistenceMapper();

    @Test
    void domainToEntity_ShouldSucceed_ReturnEntityWithGroupIdAndPayerId() {

        GroupExpenseEntity result = groupExpensePersistenceMapper.domainToEntity(EXPENSE, GROUP_ID);

        assertAll(
                () -> assertEquals(EXPENSE_ID, result.getId()),
                () -> assertEquals(GROUP_ID, result.getGroupId()),
                () -> assertEquals(TITLE, result.getTitle()),
                () -> assertEquals(PAYER_ID, result.getPayerId()),
                () -> assertEquals(AMOUNT, result.getTotalAmount()));
    }

    @Test
    void entityToDomain_ShouldSucceed_ReturnExpenseWithGivenPayer() {

        assertEquals(EXPENSE, groupExpensePersistenceMapper.entityToDomain(EXPENSE_ENTITY, PAYER));
    }
}
