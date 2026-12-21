package com.victoriasegovia.splitthebill.application.usecases;

import java.util.List;

import org.springframework.stereotype.Service;

import com.victoriasegovia.splitthebill.application.dto.ExpenseDTO;
import com.victoriasegovia.splitthebill.application.mapper.ExpenseDTOMapper;
import com.victoriasegovia.splitthebill.domain.port.in.ListExpensesInGroupPortInbound;
import com.victoriasegovia.splitthebill.domain.port.out.ExpensePortOut;

@Service
public class ListExpensesInGroupUseCase implements ListExpensesInGroupPortInbound {

    private final ExpensePortOut expenseRepository;
    private final ExpenseDTOMapper expenseDTOMapper;

    public ListExpensesInGroupUseCase(ExpensePortOut expenseRepository, ExpenseDTOMapper expenseDTOMapper) {
        this.expenseRepository = expenseRepository;
        this.expenseDTOMapper = expenseDTOMapper;
    }

    @Override
    public List<ExpenseDTO> execute(Long groupId) {
        return expenseRepository.findAllByGroupId(groupId)
                .stream()
                .map(expenseDTOMapper::domainToDTO)
                .toList();
    }
}
