package Control.Gastos.Personales.Services;

import Control.Gastos.Personales.DTOS.CategoryDTO;

import java.util.List;

public interface CategoryService {
    CategoryDTO createCategory(CategoryDTO category);
    List<CategoryDTO> listCategories();
    CategoryDTO updateCategory(int id, CategoryDTO category);
    CategoryDTO findCategoryById(int id);
    CategoryDTO deleteCategory(int id);
}
