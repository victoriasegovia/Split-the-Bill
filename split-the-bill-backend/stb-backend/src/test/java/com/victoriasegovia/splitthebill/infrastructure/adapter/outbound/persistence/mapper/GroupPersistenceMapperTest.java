package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.mapper;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupEntity;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupExpenseEntity;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupMemberEntity;

class GroupPersistenceMapperTest {

    private static final GroupMember MARTA = new GroupMember(10L, "Marta");
    private static final GroupMember UMBERTO = new GroupMember(11L, "Umberto");

    private final GroupPersistenceMapper mapper = new GroupPersistenceMapper(
            new GroupMemberPersistenceMapper(), new GroupExpensePersistenceMapper());

    @Test
    void entityToDomain_ShouldResolvePayerAmongMembers() {

        GroupEntity entity = new GroupEntity(1L, "Viaje",
                List.of(new GroupMemberEntity(10L, 1L, "Marta"), new GroupMemberEntity(11L, 1L, "Umberto")),
                List.of(new GroupExpenseEntity(100L, 1L, "Cena", 11L, 50.0)));

        Group result = mapper.entityToDomain(entity);

        assertEquals(new Group(1L, "Viaje", List.of(MARTA, UMBERTO),
                List.of(new GroupExpense(100L, "Cena", UMBERTO, 50.0))), result);
    }

    @Test
    void domainToEntity_ShouldSetGroupIdOnMembersAndExpenses() {

        Group group = new Group(1L, "Viaje", List.of(MARTA), List.of(new GroupExpense(100L, "Cena", MARTA, 50.0)));

        GroupEntity result = mapper.domainToEntity(group);

        assertAll(
                () -> assertEquals(1L, result.getId()),
                () -> assertEquals("Viaje", result.getName()),
                () -> assertEquals(1L, result.getMembers().getFirst().getGroupId()),
                () -> assertEquals(1L, result.getExpenses().getFirst().getGroupId()),
                () -> assertEquals(10L, result.getExpenses().getFirst().getPayerId()));
    }
}
