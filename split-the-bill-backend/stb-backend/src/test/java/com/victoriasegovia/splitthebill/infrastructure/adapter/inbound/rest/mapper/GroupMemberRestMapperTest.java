package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupMemberResponse;

class GroupMemberRestMapperTest {

    private static final Long MEMBER_ID = 10L;
    private static final String MEMBER_NAME = "Marta";
    private static final GroupMember MEMBER = new GroupMember(MEMBER_ID, MEMBER_NAME);
    private static final GroupMemberResponse MEMBER_RESPONSE = new GroupMemberResponse(MEMBER_ID, MEMBER_NAME);

    private final GroupMemberRestMapper groupMemberRestMapper = new GroupMemberRestMapper();

    @Test
    void domainToResponse_ShouldSucceed_ReturnResponse() {

        assertEquals(MEMBER_RESPONSE, groupMemberRestMapper.domainToResponse(MEMBER));
    }

    @Test
    void domainToResponse_ShouldNotSucceed_ThrowNullPointerException() {

        assertThrows(NullPointerException.class, () -> groupMemberRestMapper.domainToResponse(null));
    }
}
