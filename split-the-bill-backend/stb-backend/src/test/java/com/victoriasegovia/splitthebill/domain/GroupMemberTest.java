package com.victoriasegovia.splitthebill.domain;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.GroupMember;

class GroupMemberTest {

    private static final Long MEMBER_ID = 1L;
    private static final String NAME = "Marta";
    private static final String NAME_WITH_SPACES = "  Marta ";
    private static final String NAME_IN_LOWER_CASE_WITH_SPACES = " marta ";
    private static final String OTHER_NAME = "Umberto";
    private static final String BLANK = " ";
    private static final GroupMember MARTA = new GroupMember(MEMBER_ID, NAME);

    @Test
    void constructor_ShouldSucceed_TrimName() {

        assertEquals(NAME, new GroupMember(MEMBER_ID, NAME_WITH_SPACES).name());
    }

    @Test
    void constructor_ShouldNotSucceed_ThrowNullPointerException() {

        assertThrows(NullPointerException.class, () -> new GroupMember(MEMBER_ID, null));
    }

    @Test
    void constructor_ShouldNotSucceed_ThrowIllegalArgumentException() {

        assertThrows(IllegalArgumentException.class, () -> new GroupMember(MEMBER_ID, BLANK));
    }

    @Test
    void hasName_ShouldSucceed_ReturnTrueIgnoringCaseAndSpaces() {

        assertTrue(MARTA.hasName(NAME_IN_LOWER_CASE_WITH_SPACES));
    }

    @Test
    void hasName_ShouldSucceed_ReturnFalseForOtherOrNullName() {

        assertAll(
                () -> assertFalse(MARTA.hasName(OTHER_NAME)),
                () -> assertFalse(MARTA.hasName(null)));
    }
}
