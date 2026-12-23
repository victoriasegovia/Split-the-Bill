package com.victoriasegovia.splitthebill.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.GroupMember;

class GroupMemberTest {

    @Test
    void constructor_ShouldBuildMemberWithTrimmedName() {

        GroupMember result = new GroupMember(null, "  Marta ");

        assertAll(
                () -> assertNull(result.memberId()),
                () -> assertEquals("Marta", result.name()));
    }

    @Test
    void constructor_ShouldThrowWhenNameIsNull() {
        assertThrows(NullPointerException.class, () -> new GroupMember(1L, null));
    }

    @Test
    void constructor_ShouldThrowWhenNameIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> new GroupMember(1L, " "));
    }

    @Test
    void hasName_ShouldCompareIgnoringCaseAndSpaces() {

        GroupMember member = new GroupMember(1L, "Marta");

        assertAll(
                () -> assertTrue(member.hasName(" marta ")),
                () -> assertFalse(member.hasName("Umberto")),
                () -> assertFalse(member.hasName(null)));
    }
}
