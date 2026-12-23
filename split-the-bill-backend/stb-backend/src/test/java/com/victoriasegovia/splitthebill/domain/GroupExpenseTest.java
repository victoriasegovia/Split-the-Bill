package com.victoriasegovia.splitthebill.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;

class GroupExpenseTest {

    private static final Long EXPENSE_ID = 10L;
    private static final String TITLE = "Cena";
    private static final String TITLE_WITH_SPACES = " Cena ";
    private static final String BLANK = "  ";
    private static final double AMOUNT = 45.5;
    private static final double ZERO_AMOUNT = 0;
    private static final double NEGATIVE_AMOUNT = -5;
    private static final GroupMember PAYER = new GroupMember(1L, "Marta");

    @Test
    void constructor_ShouldSucceed_TrimTitle() {

        assertEquals(TITLE, new GroupExpense(EXPENSE_ID, TITLE_WITH_SPACES, PAYER, AMOUNT).title());
    }

    @Test
    void constructor_ShouldNotSucceed_ThrowNullPointerException() {

        assertAll(
                () -> assertThrows(NullPointerException.class, () -> new GroupExpense(EXPENSE_ID, null, PAYER, AMOUNT)),
                () -> assertThrows(NullPointerException.class, () -> new GroupExpense(EXPENSE_ID, TITLE, null, AMOUNT)));
    }

    @Test
    void constructor_ShouldNotSucceed_ThrowIllegalArgumentException() {

        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> new GroupExpense(EXPENSE_ID, BLANK, PAYER, AMOUNT)),
                () -> assertThrows(IllegalArgumentException.class, () -> new GroupExpense(EXPENSE_ID, TITLE, PAYER, ZERO_AMOUNT)),
                () -> assertThrows(IllegalArgumentException.class, () -> new GroupExpense(EXPENSE_ID, TITLE, PAYER, NEGATIVE_AMOUNT)));
    }
}
