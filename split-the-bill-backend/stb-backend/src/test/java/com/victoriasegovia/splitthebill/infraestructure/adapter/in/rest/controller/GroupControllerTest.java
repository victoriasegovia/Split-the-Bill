package com.victoriasegovia.splitthebill.infraestructure.adapter.in.rest.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.victoriasegovia.splitthebill.application.dto.GroupDTO;
import com.victoriasegovia.splitthebill.domain.port.in.CreateGroupPortInbound;
import com.victoriasegovia.splitthebill.domain.port.in.ListGroupByIdPortInbound;
import com.victoriasegovia.splitthebill.domain.port.in.ListGroupMembersPortInbound;
import com.victoriasegovia.splitthebill.domain.port.in.ListGroupsPortInbound;
import com.victoriasegovia.splitthebill.infraestructure.adapter.in.rest.handler.GlobalExceptionHandler;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;

class GroupControllerTest {

    private MockMvc mockMvc;
    private CreateGroupPortInbound createGroupUseCase;
    private ListGroupsPortInbound listGroupsUseCase;
    private ListGroupByIdPortInbound listGroupByIdUseCase;
    private ListGroupMembersPortInbound listGroupMembersUseCase;

    @BeforeEach
    void setUp() {

        this.createGroupUseCase = mock(CreateGroupPortInbound.class);
        this.listGroupsUseCase = mock(ListGroupsPortInbound.class);
        this.listGroupByIdUseCase = mock(ListGroupByIdPortInbound.class);
        this.listGroupMembersUseCase = mock(ListGroupMembersPortInbound.class);

        GroupController groupController = new GroupController(createGroupUseCase, listGroupsUseCase,
                listGroupByIdUseCase, listGroupMembersUseCase);

        this.mockMvc = MockMvcBuilders.standaloneSetup(groupController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void createGroup_ShouldReturn201() throws Exception {

        GroupDTO savedDto = new GroupDTO(1L, "Viaje a Granada");
        when(createGroupUseCase.execute(any(GroupDTO.class))).thenReturn(savedDto);

        mockMvc.perform(post("/api/groups")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\": \"Viaje a Granada\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.groupId").value(1))
                .andExpect(jsonPath("$.name").value("Viaje a Granada"));
    }

    @Test
    void getAllGroups_ShouldReturnList() throws Exception {

        List<GroupDTO> groups = List.of(
            new GroupDTO(1L, "Grupo A"),
            new GroupDTO(2L, "Grupo B")
        );
        when(listGroupsUseCase.execute()).thenReturn(groups);
        when(listGroupMembersUseCase.execute(anyLong())).thenReturn(List.of("User1"));

        mockMvc.perform(get("/api/groups"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Grupo A"));
    }

    @Test
    void getById_ShouldReturn404_WhenNotFound() throws Exception {

        when(listGroupByIdUseCase.execute(1L)).thenThrow(new EntityNotFoundException());

        mockMvc.perform(get("/api/groups/1"))
                .andExpect(status().isNotFound());
    }
}
