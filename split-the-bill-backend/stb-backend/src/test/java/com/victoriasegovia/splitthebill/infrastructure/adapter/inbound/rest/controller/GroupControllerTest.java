package com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.controller;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.victoriasegovia.splitthebill.domain.exception.GroupNotFoundException;
import com.victoriasegovia.splitthebill.domain.model.Group;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateGroupPortInbound;
import com.victoriasegovia.splitthebill.domain.port.inbound.GetAllGroupsPortInbound;
import com.victoriasegovia.splitthebill.domain.port.inbound.GetGroupByIdPortInbound;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.handler.GroupExceptionHandler;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper.GroupRestMapper;

class GroupControllerTest {

    private static final String GROUPS_URL = "/api/v1.0.0/groups";
    private static final Group GROUP = new Group(1L, "Viaje", List.of(new GroupMember(10L, "Marta")), List.of());

    private MockMvc mockMvc;
    private CreateGroupPortInbound createGroupUseCase;
    private GetAllGroupsPortInbound getAllGroupsUseCase;
    private GetGroupByIdPortInbound getGroupByIdUseCase;

    @BeforeEach
    void setUp() {
        createGroupUseCase = mock(CreateGroupPortInbound.class);
        getAllGroupsUseCase = mock(GetAllGroupsPortInbound.class);
        getGroupByIdUseCase = mock(GetGroupByIdPortInbound.class);

        GroupController controller = new GroupController(createGroupUseCase, getAllGroupsUseCase,
                getGroupByIdUseCase, new GroupRestMapper());

        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GroupExceptionHandler())
                .build();
    }

    @Test
    void create_ShouldReturn201() throws Exception {

        when(createGroupUseCase.create("Viaje")).thenReturn(GROUP);

        mockMvc.perform(post(GROUPS_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\": \"Viaje\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.groupId").value(1))
                .andExpect(jsonPath("$.name").value("Viaje"))
                .andExpect(jsonPath("$.memberNames[0]").value("Marta"));
    }

    @Test
    void create_ShouldReturn400_WhenNameIsBlank() throws Exception {

        mockMvc.perform(post(GROUPS_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\": \" \"}"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(createGroupUseCase);
    }

    @Test
    void getAll_ShouldReturnGroups() throws Exception {

        when(getAllGroupsUseCase.get()).thenReturn(List.of(GROUP));

        mockMvc.perform(get(GROUPS_URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Viaje"));
    }

    @Test
    void getById_ShouldReturnGroup() throws Exception {

        when(getGroupByIdUseCase.get(1L)).thenReturn(GROUP);

        mockMvc.perform(get(GROUPS_URL + "/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.groupId").value(1));
    }

    @Test
    void getById_ShouldReturn404_WhenGroupDoesNotExist() throws Exception {

        when(getGroupByIdUseCase.get(1L)).thenThrow(new GroupNotFoundException(1L));

        mockMvc.perform(get(GROUPS_URL + "/1"))
                .andExpect(status().isNotFound());
    }
}
