package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupMemberEntity;

class GroupMemberPersistenceMapperTest {

    private final GroupMemberPersistenceMapper mapper = new GroupMemberPersistenceMapper();

    @Test
    void domainToEntity_ShouldMapFieldsAndGroupId() {

        GroupMemberEntity result = mapper.domainToEntity(new GroupMember(10L, "Marta"), 1L);

        assertAll(
                () -> assertEquals(10L, result.getId()),
                () -> assertEquals(1L, result.getGroupId()),
                () -> assertEquals("Marta", result.getName()));
    }

    @Test
    void entityToDomain_ShouldMapFields() {

        GroupMember result = mapper.entityToDomain(new GroupMemberEntity(10L, 1L, "Marta"));

        assertEquals(new GroupMember(10L, "Marta"), result);
    }
}
