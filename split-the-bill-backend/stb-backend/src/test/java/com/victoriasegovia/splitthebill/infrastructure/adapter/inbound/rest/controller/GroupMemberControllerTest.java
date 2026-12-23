package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.controller;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateMemberInGroupPortInbound;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.handler.GroupMemberExceptionHandler;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper.GroupMemberRestMapper;

class GroupMemberControllerTest {

    private static final Long GROUP_ID = 1L;
    private static final String MEMBERS_URL = "/api/v1.0.0/groups/" + GROUP_ID + "/members";
    private static final GroupMember NEW_MEMBER = new GroupMember(null, "Marta");

    private MockMvc mockMvc;
    private CreateMemberInGroupPortInbound createMemberInGroupUseCase;

    @BeforeEach
    void setUp() {
        createMemberInGroupUseCase = mock(CreateMemberInGroupPortInbound.class);

        GroupMemberController controller = new GroupMemberController(createMemberInGroupUseCase,
                new GroupMemberRestMapper());

        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GroupMemberExceptionHandler())
                .build();
    }

    @Test
    void createMemberInGroup_ShouldReturn201() throws Exception {

        when(createMemberInGroupUseCase.create(eq(GROUP_ID), eq(NEW_MEMBER))).thenReturn(new GroupMember(10L, "Marta"));

        mockMvc.perform(post(MEMBERS_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\": \"Marta\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.userId").value(10))
                .andExpect(jsonPath("$.name").value("Marta"));
    }

    @Test
    void createMemberInGroup_ShouldReturn400_WhenNameIsMissing() throws Exception {

        mockMvc.perform(post(MEMBERS_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(createMemberInGroupUseCase);
    }

    @Test
    void createMemberInGroup_ShouldReturn404_WhenGroupDoesNotExist() throws Exception {

        when(createMemberInGroupUseCase.create(eq(GROUP_ID), eq(NEW_MEMBER))).thenThrow(new GroupNotFoundException(GROUP_ID));

        mockMvc.perform(post(MEMBERS_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\": \"Marta\"}"))
                .andExpect(status().isNotFound());
    }
}
