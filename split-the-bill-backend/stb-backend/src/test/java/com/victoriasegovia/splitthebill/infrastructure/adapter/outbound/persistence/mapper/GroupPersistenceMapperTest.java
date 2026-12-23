package com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.mapper;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupEntity;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupExpenseEntity;
import com.victoriasegovia.splitthebill.infrastructure.adapter.outbound.persistence.entity.GroupMemberEntity;

class GroupPersistenceMapperTest {

    private static final Long GROUP_ID = 1L;
    private static final String GROUP_NAME = "Viaje";
    private static final Long MARTA_ID = 10L;
    private static final Long UMBERTO_ID = 11L;

    private static final GroupMember MARTA = new GroupMember(MARTA_ID, "Marta");
    private static final GroupMember UMBERTO = new GroupMember(UMBERTO_ID, "Umberto");
    private static final GroupExpense EXPENSE_PAID_BY_UMBERTO = new GroupExpense(100L, "Cena", UMBERTO, 50.0);
    private static final Group GROUP = new Group(GROUP_ID, GROUP_NAME, List.of(MARTA, UMBERTO),
            List.of(EXPENSE_PAID_BY_UMBERTO));

    private static final GroupMemberEntity MARTA_ENTITY = new GroupMemberEntity(MARTA_ID, GROUP_ID, "Marta");
    private static final GroupMemberEntity UMBERTO_ENTITY = new GroupMemberEntity(UMBERTO_ID, GROUP_ID, "Umberto");
    private static final GroupExpenseEntity EXPENSE_ENTITY = new GroupExpenseEntity(100L, GROUP_ID, "Cena", UMBERTO_ID, 50.0);
    private static final GroupEntity GROUP_ENTITY = new GroupEntity(GROUP_ID, GROUP_NAME,
            List.of(MARTA_ENTITY, UMBERTO_ENTITY), List.of(EXPENSE_ENTITY));

    private final GroupMemberPersistenceMapper groupMemberPersistenceMapper = mock(GroupMemberPersistenceMapper.class);
    private final GroupExpensePersistenceMapper groupExpensePersistenceMapper = mock(GroupExpensePersistenceMapper.class);
    private final GroupPersistenceMapper groupPersistenceMapper = new GroupPersistenceMapper(groupMemberPersistenceMapper,
            groupExpensePersistenceMapper);

    @Test
    void entityToDomain_ShouldSucceed_ReturnGroupWithPayerResolvedAmongMembers() {

        when(groupMemberPersistenceMapper.entityToDomain(MARTA_ENTITY)).thenReturn(MARTA);
        when(groupMemberPersistenceMapper.entityToDomain(UMBERTO_ENTITY)).thenReturn(UMBERTO);
        when(groupExpensePersistenceMapper.entityToDomain(EXPENSE_ENTITY, UMBERTO)).thenReturn(EXPENSE_PAID_BY_UMBERTO);

        assertEquals(GROUP, groupPersistenceMapper.entityToDomain(GROUP_ENTITY));
    }

    @Test
    void domainToEntity_ShouldSucceed_ReturnEntityWithMembersAndExpenses() {

        when(groupMemberPersistenceMapper.domainToEntity(MARTA, GROUP_ID)).thenReturn(MARTA_ENTITY);
        when(groupMemberPersistenceMapper.domainToEntity(UMBERTO, GROUP_ID)).thenReturn(UMBERTO_ENTITY);
        when(groupExpensePersistenceMapper.domainToEntity(EXPENSE_PAID_BY_UMBERTO, GROUP_ID)).thenReturn(EXPENSE_ENTITY);

        GroupEntity result = groupPersistenceMapper.domainToEntity(GROUP);

        assertAll(
                () -> assertEquals(GROUP_ID, result.getId()),
                () -> assertEquals(GROUP_NAME, result.getName()),
                () -> assertEquals(List.of(MARTA_ENTITY, UMBERTO_ENTITY), result.getMembers()),
                () -> assertEquals(List.of(EXPENSE_ENTITY), result.getExpenses()));
    }
}
