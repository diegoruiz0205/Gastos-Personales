package Control.Gastos.Personales.Services;

import Control.Gastos.Personales.DTOS.SavingsDTO;
import Control.Gastos.Personales.Entities.Savings;
import Control.Gastos.Personales.Entities.Users;

import java.util.List;

public interface SavingService {
    SavingsDTO createSaving(SavingsDTO savingsDTO);
    List<SavingsDTO> listSavings();
    SavingsDTO updateSaving(int id, Savings savingUpdate);
    SavingsDTO findSavingById(int id);
    void deleteSavingById(int id);
}
