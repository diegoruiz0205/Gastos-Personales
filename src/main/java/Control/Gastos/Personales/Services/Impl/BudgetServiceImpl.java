package Control.Gastos.Personales.Services.Impl;

import Control.Gastos.Personales.DTOS.BudgetDTO;
import Control.Gastos.Personales.Entities.Budget;
import Control.Gastos.Personales.Entities.Categories;
import Control.Gastos.Personales.Entities.Users;
import Control.Gastos.Personales.Exceptions.GenericException;
import Control.Gastos.Personales.Exceptions.ResourceNotFoundExceptions;
import Control.Gastos.Personales.Repositories.BudgetRepository;
import Control.Gastos.Personales.Repositories.UsersRepositories;
import Control.Gastos.Personales.Services.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BudgetServiceImpl implements BudgetService {

    @Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private UsersRepositories usersRepositories;

    private BudgetDTO mapToDTO(Budget budget) {
        return BudgetDTO.builder()
                .id(budget.getId())
                .amount(budget.getAmount())
                .description(budget.getDescription())
                .dateStart(budget.getDateStart())
                .dateEnd(budget.getDateEnd())
                .userId(budget.getUser_id().getUser_id())
                .build();
    }

    private Budget mapToEntity(BudgetDTO dto) {
        Users user = usersRepositories.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundExceptions("Usuario no encontrado con ID: " + dto.getUserId()));

        return Budget.builder()
                .amount(dto.getAmount())
                .description(dto.getDescription())
                .dateStart(dto.getDateStart())
                .dateEnd(dto.getDateEnd())
                .user_id(user)
                .build();
    }


    @Override
    public BudgetDTO createBudget(BudgetDTO budget) {
        //Valida si ya existe la categoria
        Budget budget1 = mapToEntity(budget);
        Budget saved = budgetRepository.save(budget1);
        return mapToDTO(saved);
    }

    @Override
    public List<BudgetDTO> listBudget() {
        return budgetRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public BudgetDTO updateBudget(int id, BudgetDTO budget) {
        Budget existing = budgetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Presupuesto no encontrado con ID: " + id));

        existing.setAmount(budget.getAmount());
        existing.setDescription(budget.getDescription());
        existing.setDateStart(budget.getDateStart());
        existing.setDateEnd(budget.getDateEnd());

        Budget updated = budgetRepository.save(existing);
        return mapToDTO(updated);
    }

    @Override
    public BudgetDTO findBudgetById(int id) {
        Budget budget = budgetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Presupuesto no encontrado con ID: " + id));
        return mapToDTO(budget);
    }

    @Override
    public void deleteBudget(int id) {
        if (!budgetRepository.existsById(id)) {
            throw new ResourceNotFoundExceptions("Presupuesto no encontrado con ID: " + id);
        }
        budgetRepository.deleteById(id);
    }
}
