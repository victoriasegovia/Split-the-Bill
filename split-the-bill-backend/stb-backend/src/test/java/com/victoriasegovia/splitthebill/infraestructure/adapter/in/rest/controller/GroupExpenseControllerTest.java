package com.victoriasegovia.splitthebill.infraestructure.adapter.in.rest.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.victoriasegovia.splitthebill.application.dto.ExpenseDTO;
import com.victoriasegovia.splitthebill.domain.port.in.AddExpenseToGroupPortInbound;
import com.victoriasegovia.splitthebill.domain.port.in.CreateExpensePortInbound;
import com.victoriasegovia.splitthebill.domain.port.in.ListExpensesInGroupPortInbound;
import com.victoriasegovia.splitthebill.infraestructure.adapter.in.rest.handler.GlobalExceptionHandler;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.springframework.http.MediaType;

class GroupExpenseControllerTest {

    private MockMvc mockMvc;
    private CreateExpensePortInbound createExpenseUseCase;
    private AddExpenseToGroupPortInbound addExpenseToGroupUseCase;
    private ListExpensesInGroupPortInbound listExpensesInGroupUseCase;

    @BeforeEach
    void setUp() {
        this.createExpenseUseCase = mock(CreateExpensePortInbound.class);
        this.addExpenseToGroupUseCase = mock(AddExpenseToGroupPortInbound.class);
        this.listExpensesInGroupUseCase = mock(ListExpensesInGroupPortInbound.class);

        GroupExpenseController controller = new GroupExpenseController(createExpenseUseCase,
                addExpenseToGroupUseCase, listExpensesInGroupUseCase);

        this.mockMvc = MockMvcBuilders.standaloneSetup(controller)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void createExpense_ShouldReturn201() throws Exception {

        Long groupId = 1L;
        ExpenseDTO expenseMock = new ExpenseDTO(100L, "Cena", 10L, groupId, 50.0);

        when(createExpenseUseCase.execute(any(ExpenseDTO.class)))
                .thenReturn(expenseMock);

        mockMvc.perform(post("/api/groups/" + groupId + "/expenses")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{"
                        + "\"title\": \"Cena\", "
                        + "\"payerId\": 10, "
                        + "\"groupId\": 1, "
                        + "\"totalAmount\": 50.0"
                        + "}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.expenseId").value(100))
                .andExpect(jsonPath("$.title").value("Cena"))
                .andExpect(jsonPath("$.totalAmount").value(50.0))
                .andExpect(jsonPath("$.payerId").value(10))
                .andExpect(jsonPath("$.groupId").value(1));

        verify(addExpenseToGroupUseCase).execute(100L, groupId);
    }

    @Test
    void getExpensesByGroupId_ShouldReturnList() throws Exception {

        Long groupId = 1L;
        List<ExpenseDTO> expenses = List.of(
                new ExpenseDTO(1L, "Cena", 1L, groupId, 87.46));
        when(listExpensesInGroupUseCase.execute(groupId)).thenReturn(expenses);

        mockMvc.perform(get("/api/groups/" + groupId + "/expenses"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Cena"));
    }
}
