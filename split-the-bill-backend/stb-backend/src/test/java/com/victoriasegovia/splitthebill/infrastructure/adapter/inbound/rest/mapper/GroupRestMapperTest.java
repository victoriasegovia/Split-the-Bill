package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.model.PageResult;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.GroupPageResponse;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.v1.dto.GroupResponse;

class GroupRestMapperTest {

    private static final Long GROUP_ID = 1L;
    private static final String GROUP_NAME = "Viaje";
    private static final String MARTA = "Marta";
    private static final String UMBERTO = "Umberto";
    private static final Group GROUP = new Group(GROUP_ID, GROUP_NAME,
            List.of(new GroupMember(10L, MARTA), new GroupMember(11L, UMBERTO)), List.of());
    private static final GroupResponse GROUP_RESPONSE = new GroupResponse(GROUP_ID, GROUP_NAME, List.of(MARTA, UMBERTO));

    private static final int PAGE = 0;
    private static final int SIZE = 20;
    private static final long TOTAL_ELEMENTS = 1L;
    private static final int TOTAL_PAGES = 1;
    private static final PageResult<Group> GROUP_PAGE = new PageResult<>(List.of(GROUP), PAGE, SIZE, TOTAL_ELEMENTS);
    private static final GroupPageResponse GROUP_PAGE_RESPONSE = new GroupPageResponse(List.of(GROUP_RESPONSE), PAGE, SIZE, TOTAL_ELEMENTS, TOTAL_PAGES);

    private final GroupRestMapper groupRestMapper = new GroupRestMapper();

    @Test
    void domainToResponse_ShouldSucceed_ReturnResponseWithMemberNames() {

        assertEquals(GROUP_RESPONSE, groupRestMapper.domainToResponse(GROUP));
    }

    @Test
    void domainToResponse_ShouldNotSucceed_ThrowNullPointerException() {

        assertThrows(NullPointerException.class, () -> groupRestMapper.domainToResponse(null));
    }

    @Test
    void domainToPageResponse_ShouldSucceed_ReturnPageResponse() {

        assertEquals(GROUP_PAGE_RESPONSE, groupRestMapper.domainToPageResponse(GROUP_PAGE));
    }

    @Test
    void domainToPageResponse_ShouldNotSucceed_ThrowNullPointerException() {

        assertThrows(NullPointerException.class, () -> groupRestMapper.domainToPageResponse(null));
    }
}
