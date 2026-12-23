package com.victoriasegovia.splitthebill.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.exception.MemberNotFoundInGroupException;
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;

class GroupTest {

    private static final GroupMember MARTA = new GroupMember(1L, "Marta");
    private static final GroupMember UMBERTO = new GroupMember(2L, "Umberto");

    @Test
    void constructor_ShouldBuildGroupWithTrimmedName() {

        Group result = new Group(null, "  Viaje a Granada  ", List.of(), List.of());

        assertAll(
                () -> assertNull(result.groupId()),
                () -> assertEquals("Viaje a Granada", result.name()),
                () -> assertTrue(result.members().isEmpty()),
                () -> assertTrue(result.expenses().isEmpty()));
    }

    @Test
    void constructor_ShouldThrowWhenNameIsNull() {
        assertThrows(NullPointerException.class, () -> new Group(null, null, List.of(), List.of()));
    }

    @Test
    void constructor_ShouldThrowWhenNameIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> new Group(null, "   ", List.of(), List.of()));
    }

    @Test
    void constructor_ShouldReplaceNullCollectionsWithEmptyLists() {

        Group result = new Group(1L, "Cena", null, null);

        assertAll(
                () -> assertTrue(result.members().isEmpty()),
                () -> assertTrue(result.expenses().isEmpty()));
    }

    @Test
    void members_ShouldBeUnmodifiable() {

        List<GroupMember> members = new Group(1L, "Cena", List.of(MARTA), List.of()).members();

        assertThrows(UnsupportedOperationException.class, () -> members.add(UMBERTO));
    }

    @Test
    void addMember_ShouldReturnGroupWithNewMemberAndKeepOriginalUnchanged() {

        Group group = new Group(1L, "Cena", List.of(MARTA), List.of());

        Group result = group.addMember(UMBERTO);

        assertAll(
                () -> assertEquals(List.of(MARTA, UMBERTO), result.members()),
                () -> assertEquals(List.of(MARTA), group.members()));
    }

    @Test
    void addMember_ShouldThrowWhenMemberIsNull() {

        Group group = new Group(1L, "Cena", List.of(), List.of());

        assertThrows(NullPointerException.class, () -> group.addMember(null));
    }

    @Test
    void addExpense_ShouldReturnGroupWithNewExpenseAndKeepOriginalUnchanged() {

        Group group = new Group(1L, "Cena", List.of(MARTA), List.of());
        GroupExpense pizza = new GroupExpense(null, "Pizza", MARTA, 30.0);

        Group result = group.addExpense(pizza);

        assertAll(
                () -> assertEquals(List.of(pizza), result.expenses()),
                () -> assertTrue(group.expenses().isEmpty()));
    }

    @Test
    void addExpense_ShouldThrowWhenPayerIsNotAMember() {

        Group group = new Group(1L, "Cena", List.of(MARTA), List.of());
        GroupExpense pizza = new GroupExpense(null, "Pizza", UMBERTO, 30.0);

        assertThrows(MemberNotFoundInGroupException.class, () -> group.addExpense(pizza));
    }

    @Test
    void addExpense_ShouldThrowWhenExpenseIsNull() {

        Group group = new Group(1L, "Cena", List.of(MARTA), List.of());

        assertThrows(NullPointerException.class, () -> group.addExpense(null));
    }
}
