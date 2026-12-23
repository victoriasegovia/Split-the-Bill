package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.mapper;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupMemberEntity;

class GroupMemberPersistenceMapperTest {

    private static final Long GROUP_ID = 1L;
    private static final Long MEMBER_ID = 10L;
    private static final String MEMBER_NAME = "Marta";
    private static final GroupMember MEMBER = new GroupMember(MEMBER_ID, MEMBER_NAME);
    private static final GroupMemberEntity MEMBER_ENTITY = new GroupMemberEntity(MEMBER_ID, GROUP_ID, MEMBER_NAME);

    private final GroupMemberPersistenceMapper groupMemberPersistenceMapper = new GroupMemberPersistenceMapper();

    @Test
    void domainToEntity_ShouldSucceed_ReturnEntityWithGroupId() {

        GroupMemberEntity result = groupMemberPersistenceMapper.domainToEntity(MEMBER, GROUP_ID);

        assertAll(
                () -> assertEquals(MEMBER_ID, result.getId()),
                () -> assertEquals(GROUP_ID, result.getGroupId()),
                () -> assertEquals(MEMBER_NAME, result.getName()));
    }

    @Test
    void entityToDomain_ShouldSucceed_ReturnMember() {

        assertEquals(MEMBER, groupMemberPersistenceMapper.entityToDomain(MEMBER_ENTITY));
    }
}
