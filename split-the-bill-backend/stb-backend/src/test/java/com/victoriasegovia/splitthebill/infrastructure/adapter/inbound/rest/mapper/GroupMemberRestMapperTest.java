package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupMemberResponse;

class GroupMemberRestMapperTest {

    private final GroupMemberRestMapper mapper = new GroupMemberRestMapper();

    @Test
    void domainToResponse_ShouldMapFields() {

        GroupMemberResponse result = mapper.domainToResponse(new GroupMember(10L, "Marta"));

        assertEquals(new GroupMemberResponse(10L, "Marta"), result);
    }

    @Test
    void domainToResponse_ShouldThrowWhenMemberIsNull() {
        assertThrows(NullPointerException.class, () -> mapper.domainToResponse(null));
    }
}
