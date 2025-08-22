package Control.Gastos.Personales.Repositories;

import Control.Gastos.Personales.Entities.Bills;
import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillRepository extends JpaRepository<Bills, Integer> {
}
