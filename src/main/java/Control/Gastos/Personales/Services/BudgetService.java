package Control.Gastos.Personales.Services;

import Control.Gastos.Personales.DTOS.BudgetDTO;
import Control.Gastos.Personales.DTOS.CategoryDTO;

import java.util.List;

public interface BudgetService {
    BudgetDTO createBudget(BudgetDTO budget);
    List<BudgetDTO> listBudget();
    BudgetDTO updateBudget(int id, BudgetDTO budget);
    BudgetDTO findBudgetById(int id);
    void deleteBudget(int id);
}
