package com.victoriasegovia.splitthebill.infraestructure.adapter.in.rest.dto;

import com.victoriasegovia.splitthebill.application.dto.ExpenseDTO;

public final class ExpenseRequestResponseMapper {
    
    private ExpenseRequestResponseMapper() {}

    public static ExpenseResponse domainDTOToResponse(ExpenseDTO expenseDTO) {
        return new ExpenseResponse(
            expenseDTO.expenseId(),
            expenseDTO.title(),
            expenseDTO.payerId(),
            expenseDTO.groupId(),
            expenseDTO.totalAmount()
        );
    }

    public static ExpenseDTO requestToDomainDTO(ExpenseRequest expenseRequest) {
        return new ExpenseDTO(
            expenseRequest.expenseId(),
            expenseRequest.title(),
            expenseRequest.payerId(),
            expenseRequest.groupId(),
            expenseRequest.totalAmount()
        );
    }
}
