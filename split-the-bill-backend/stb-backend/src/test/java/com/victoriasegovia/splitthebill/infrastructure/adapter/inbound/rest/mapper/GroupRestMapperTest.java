package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupResponse;

class GroupRestMapperTest {

    private static final Long GROUP_ID = 1L;
    private static final String GROUP_NAME = "Viaje";
    private static final String MARTA = "Marta";
    private static final String UMBERTO = "Umberto";
    private static final Group GROUP = new Group(GROUP_ID, GROUP_NAME,
            List.of(new GroupMember(10L, MARTA), new GroupMember(11L, UMBERTO)), List.of());
    private static final GroupResponse GROUP_RESPONSE = new GroupResponse(GROUP_ID, GROUP_NAME, List.of(MARTA, UMBERTO));

    private final GroupRestMapper groupRestMapper = new GroupRestMapper();

    @Test
    void domainToResponse_ShouldSucceed_ReturnResponseWithMemberNames() {

        assertEquals(GROUP_RESPONSE, groupRestMapper.domainToResponse(GROUP));
    }

    @Test
    void domainToResponse_ShouldNotSucceed_ThrowNullPointerException() {

        assertThrows(NullPointerException.class, () -> groupRestMapper.domainToResponse(null));
    }
}
