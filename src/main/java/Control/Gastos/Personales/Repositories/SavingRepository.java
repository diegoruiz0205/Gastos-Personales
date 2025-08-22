package Control.Gastos.Personales.Repositories;

import Control.Gastos.Personales.Entities.Savings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SavingRepository extends JpaRepository<Savings, Integer> {
}
