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
import com.victoriasegovia.splitthebill.domain.exception.MemberNotFoundInGroupException;
import com.victoriasegovia.splitthebill.domain.model.GroupExpense;
import com.victoriasegovia.splitthebill.domain.model.GroupMember;
import com.victoriasegovia.splitthebill.domain.port.inbound.CreateExpenseInGroupPortInbound;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.handler.GroupExpenseExceptionHandler;
import com.victoriasegovia.splitthebill.infrastructure.adapter.inbound.rest.mapper.GroupExpenseRestMapper;

class GroupExpenseControllerTest {

    private static final Long GROUP_ID = 1L;
    private static final String EXPENSES_URL = "/api/v1.0.0/groups/" + GROUP_ID + "/expenses";
    private static final String BODY = """
            {"title": "Cena", "payer": {"userId": 10, "name": "Marta"}, "totalAmount": 50.0}
            """;
    private static final GroupMember PAYER = new GroupMember(10L, "Marta");
    private static final GroupExpense NEW_EXPENSE = new GroupExpense(null, "Cena", PAYER, 50.0);

    private MockMvc mockMvc;
    private CreateExpenseInGroupPortInbound createExpenseInGroupUseCase;

    @BeforeEach
    void setUp() {
        createExpenseInGroupUseCase = mock(CreateExpenseInGroupPortInbound.class);

        GroupExpenseController controller = new GroupExpenseController(createExpenseInGroupUseCase,
                new GroupExpenseRestMapper());

        mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GroupExpenseExceptionHandler())
                .build();
    }

    @Test
    void createExpenseInGroup_ShouldReturn201() throws Exception {

        when(createExpenseInGroupUseCase.create(eq(GROUP_ID), eq(NEW_EXPENSE)))
                .thenReturn(new GroupExpense(100L, "Cena", PAYER, 50.0));

        mockMvc.perform(post(EXPENSES_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(BODY))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.expenseId").value(100))
                .andExpect(jsonPath("$.title").value("Cena"))
                .andExpect(jsonPath("$.payerId").value(10))
                .andExpect(jsonPath("$.groupId").value(1))
                .andExpect(jsonPath("$.totalAmount").value(50.0));
    }

    @Test
    void createExpenseInGroup_ShouldReturn400_WhenPayerIsMissing() throws Exception {

        mockMvc.perform(post(EXPENSES_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\": \"Cena\", \"totalAmount\": 50.0}"))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(createExpenseInGroupUseCase);
    }

    @Test
    void createExpenseInGroup_ShouldReturn404_WhenPayerIsNotAMember() throws Exception {

        when(createExpenseInGroupUseCase.create(eq(GROUP_ID), eq(NEW_EXPENSE)))
                .thenThrow(new MemberNotFoundInGroupException(GROUP_ID));

        mockMvc.perform(post(EXPENSES_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(BODY))
                .andExpect(status().isNotFound());
    }

    @Test
    void createExpenseInGroup_ShouldReturn404_WhenGroupDoesNotExist() throws Exception {

        when(createExpenseInGroupUseCase.create(eq(GROUP_ID), eq(NEW_EXPENSE)))
                .thenThrow(new GroupNotFoundException(GROUP_ID));

        mockMvc.perform(post(EXPENSES_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .content(BODY))
                .andExpect(status().isNotFound());
    }
}
