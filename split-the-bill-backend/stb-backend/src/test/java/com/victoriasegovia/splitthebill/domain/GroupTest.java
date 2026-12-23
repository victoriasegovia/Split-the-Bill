package com.victoriasegovia.splitthebill.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.exception.MemberNotFoundInGroupException;
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;

class GroupTest {

    private static final Long GROUP_ID = 1L;
    private static final String GROUP_NAME = "Viaje";
    private static final String GROUP_NAME_WITH_SPACES = "  Viaje  ";
    private static final String BLANK = "   ";
    private static final GroupMember MARTA = new GroupMember(1L, "Marta");
    private static final GroupMember UMBERTO = new GroupMember(2L, "Umberto");
    private static final GroupExpense EXPENSE_PAID_BY_MARTA = new GroupExpense(null, "Pizza", MARTA, 30.0);
    private static final GroupExpense EXPENSE_PAID_BY_UMBERTO = new GroupExpense(null, "Pizza", UMBERTO, 30.0);

    private static final Group GROUP = new Group(GROUP_ID, GROUP_NAME, List.of(MARTA), List.of());

    @Test
    void constructor_ShouldSucceed_TrimName() {

        assertEquals(GROUP_NAME, new Group(GROUP_ID, GROUP_NAME_WITH_SPACES, List.of(), List.of()).name());
    }

    @Test
    void constructor_ShouldSucceed_ReplaceNullListsWithEmptyLists() {

        Group group = new Group(GROUP_ID, GROUP_NAME, null, null);

        assertAll(
                () -> assertEquals(List.of(), group.members()),
                () -> assertEquals(List.of(), group.expenses()));
    }

    @Test
    void constructor_ShouldNotSucceed_ThrowNullPointerException() {

        assertThrows(NullPointerException.class, () -> new Group(GROUP_ID, null, List.of(), List.of()));
    }

    @Test
    void constructor_ShouldNotSucceed_ThrowIllegalArgumentException() {

        assertThrows(IllegalArgumentException.class, () -> new Group(GROUP_ID, BLANK, List.of(), List.of()));
    }

    @Test
    void members_ShouldNotSucceed_ThrowUnsupportedOperationException() {

        assertThrows(UnsupportedOperationException.class, () -> GROUP.members().add(UMBERTO));
    }

    @Test
    void addMember_ShouldSucceed_ReturnGroupWithNewMember() {

        Group result = GROUP.addMember(UMBERTO);

        assertAll(
                () -> assertEquals(List.of(MARTA, UMBERTO), result.members()),
                () -> assertEquals(List.of(MARTA), GROUP.members()));
    }

    @Test
    void addMember_ShouldNotSucceed_ThrowNullPointerException() {

        assertThrows(NullPointerException.class, () -> GROUP.addMember(null));
    }

    @Test
    void addExpense_ShouldSucceed_ReturnGroupWithNewExpense() {

        Group result = GROUP.addExpense(EXPENSE_PAID_BY_MARTA);

        assertAll(
                () -> assertEquals(List.of(EXPENSE_PAID_BY_MARTA), result.expenses()),
                () -> assertEquals(List.of(), GROUP.expenses()));
    }

    @Test
    void addExpense_ShouldNotSucceed_ThrowMemberNotFoundInGroupException() {

        assertThrows(MemberNotFoundInGroupException.class, () -> GROUP.addExpense(EXPENSE_PAID_BY_UMBERTO));
    }

    @Test
    void addExpense_ShouldNotSucceed_ThrowNullPointerException() {

        assertThrows(NullPointerException.class, () -> GROUP.addExpense(null));
    }
}
