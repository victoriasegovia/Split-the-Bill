package com.victoriasegovia.splitthebill.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;

class GroupExpenseTest {

    private static final GroupMember PAYER = new GroupMember(1L, "Marta");

    @Test
    void constructor_ShouldBuildExpenseWithTrimmedTitle() {

        GroupExpense result = new GroupExpense(10L, " Cena ", PAYER, 45.5);

        assertAll(
                () -> assertEquals(10L, result.expenseId()),
                () -> assertEquals("Cena", result.title()),
                () -> assertEquals(PAYER, result.payer()),
                () -> assertEquals(45.5, result.totalAmount()));
    }

    @Test
    void constructor_ShouldThrowWhenTitleIsNull() {
        assertThrows(NullPointerException.class, () -> new GroupExpense(1L, null, PAYER, 10.0));
    }

    @Test
    void constructor_ShouldThrowWhenTitleIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> new GroupExpense(1L, "  ", PAYER, 10.0));
    }

    @Test
    void constructor_ShouldThrowWhenPayerIsNull() {
        assertThrows(NullPointerException.class, () -> new GroupExpense(1L, "Cena", null, 10.0));
    }

    @Test
    void constructor_ShouldThrowWhenAmountIsNotPositive() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new GroupExpense(1L, "Cena", PAYER, 0)),
                () -> assertThrows(IllegalArgumentException.class, () -> new GroupExpense(1L, "Cena", PAYER, -5)));
    }
}
