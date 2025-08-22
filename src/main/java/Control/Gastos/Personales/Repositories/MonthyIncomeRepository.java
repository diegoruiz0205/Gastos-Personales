package Control.Gastos.Personales.Repositories;

import Control.Gastos.Personales.Entities.MonthyIncome;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MonthyIncomeRepository extends JpaRepository<MonthyIncome, Integer> {

}
