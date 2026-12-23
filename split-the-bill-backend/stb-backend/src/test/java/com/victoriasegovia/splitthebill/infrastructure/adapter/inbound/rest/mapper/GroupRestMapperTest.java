package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.dto.response.GroupResponse;

class GroupRestMapperTest {

    private final GroupRestMapper mapper = new GroupRestMapper();

    @Test
    void domainToResponse_ShouldMapFieldsWithMemberNames() {
        Group group = new Group(1L, "Viaje", List.of(new GroupMember(10L, "Marta"), new GroupMember(11L, "Umberto")), List.of());

        GroupResponse result = mapper.domainToResponse(group);

        assertEquals(new GroupResponse(1L, "Viaje", List.of("Marta", "Umberto")), result);
    }

    @Test
    void domainToResponse_ShouldThrowWhenGroupIsNull() {
        assertThrows(NullPointerException.class, () -> mapper.domainToResponse(null));
    }
}
