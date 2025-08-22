package Control.Gastos.Personales.Repositories;

import Control.Gastos.Personales.Entities.Categories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Categories, Integer> {
    boolean existsByName(String name);
    Optional<Categories> findByName(String name);
}
