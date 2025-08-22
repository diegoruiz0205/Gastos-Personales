package Control.Gastos.Personales.Services;


import Control.Gastos.Personales.DTOS.CategoryDTO;
import Control.Gastos.Personales.DTOS.MonthyIncomeDTO;

import java.util.List;

public interface MonthyIncomeService {
    MonthyIncomeDTO createMonthyIncome(MonthyIncomeDTO monthyIncomeDTO);
    List<MonthyIncomeDTO> listMonthyIncome();
    MonthyIncomeDTO updateMonthyIncome(int id, MonthyIncomeDTO monthyIncomeDTO);
    MonthyIncomeDTO findMonthyIncomeById(int id);
    MonthyIncomeDTO deleteMonthyIncome(int id);
}
