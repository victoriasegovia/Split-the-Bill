package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupExpenseEntity;

class GroupExpensePersistenceMapperTest {

    private static final GroupMember PAYER = new GroupMember(10L, "Marta");

    private final GroupExpensePersistenceMapper mapper = new GroupExpensePersistenceMapper();

    @Test
    void domainToEntity_ShouldMapFieldsWithGroupIdAndPayerId() {

        GroupExpenseEntity result = mapper.domainToEntity(new GroupExpense(100L, "Cena", PAYER, 50.0), 1L);

        assertAll(
                () -> assertEquals(100L, result.getId()),
                () -> assertEquals(1L, result.getGroupId()),
                () -> assertEquals("Cena", result.getTitle()),
                () -> assertEquals(10L, result.getPayerId()),
                () -> assertEquals(50.0, result.getTotalAmount()));
    }

    @Test
    void entityToDomain_ShouldMapFieldsWithGivenPayer() {

        GroupExpense result = mapper.entityToDomain(new GroupExpenseEntity(100L, 1L, "Cena", 10L, 50.0), PAYER);

        assertEquals(new GroupExpense(100L, "Cena", PAYER, 50.0), result);
    }
}
