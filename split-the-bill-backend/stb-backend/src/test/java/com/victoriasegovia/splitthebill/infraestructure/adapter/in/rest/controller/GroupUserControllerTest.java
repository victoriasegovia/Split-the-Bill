package com.victoriasegovia.splitthebill.infraestructure.adapter.in.rest.controller;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.victoriasegovia.splitthebill.application.dto.UserDTO;
import com.victoriasegovia.splitthebill.domain.port.in.AddUserToGroupPortInbound;
import com.victoriasegovia.splitthebill.domain.port.in.CreateUserPortInbound;
import com.victoriasegovia.splitthebill.domain.port.in.ListUsersInGroupPortInbound;
import com.victoriasegovia.splitthebill.infraestructure.adapter.in.rest.handler.GlobalExceptionHandler;

import org.springframework.http.MediaType;

class GroupUserControllerTest {

    private MockMvc mockMvc;
    private CreateUserPortInbound createUserUseCase;
    private AddUserToGroupPortInbound addUserToGroupUseCase;
    private ListUsersInGroupPortInbound listUsersInGroupUseCase;

    @BeforeEach
    void setUp() {
        this.createUserUseCase = mock(CreateUserPortInbound.class);
        this.addUserToGroupUseCase = mock(AddUserToGroupPortInbound.class);
        this.listUsersInGroupUseCase = mock(ListUsersInGroupPortInbound.class);

        GroupUserController controller = new GroupUserController(createUserUseCase, addUserToGroupUseCase,
                listUsersInGroupUseCase);

        this.mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void getUsersByGroupId_ShouldReturnList() throws Exception {

        Long groupId = 1L;
        UserDTO user = new UserDTO(10L, "Victoria");
        when(listUsersInGroupUseCase.execute(groupId)).thenReturn(List.of(user));

        mockMvc.perform(get("/api/groups/" + groupId + "/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Victoria"));

        verify(listUsersInGroupUseCase).execute(groupId);
    }

    @Test
    void createUserInGroup_ShouldReturn201() throws Exception {

        Long groupId = 1L;
        UserDTO savedUser = new UserDTO(10L, "Victoria");

        when(createUserUseCase.execute(any(UserDTO.class), eq(groupId)))
                .thenReturn(savedUser);

        mockMvc.perform(post("/api/groups/" + groupId + "/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"name\": \"Victoria\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.userId").value(10))
                .andExpect(jsonPath("$.name").value("Victoria"));

        verify(createUserUseCase).execute(any(UserDTO.class), eq(groupId));
        verify(addUserToGroupUseCase).execute(10L, groupId);
    }
}
