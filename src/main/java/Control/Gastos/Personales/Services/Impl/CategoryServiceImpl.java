package Control.Gastos.Personales.Services.Impl;

import Control.Gastos.Personales.DTOS.CategoryDTO;
import Control.Gastos.Personales.Entities.Categories;
import Control.Gastos.Personales.Entities.Users;
import Control.Gastos.Personales.Exceptions.GenericException;
import Control.Gastos.Personales.Exceptions.ResourceNotFoundExceptions;
import Control.Gastos.Personales.Repositories.CategoryRepository;
import Control.Gastos.Personales.Services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    // Convertir de entidad a DTO (para retornar la categoria)
    private CategoryDTO mapToDTO(Categories category) {
        return CategoryDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }

    // Convertir de DTO a entidad (para guardar en BD)
    private Categories mapToEntity(CategoryDTO dto) {
        return Categories.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
    }

    @Override
    public CategoryDTO createCategory(CategoryDTO category) {
        //Valida si ya existe la categoria
        if(categoryRepository.existsByName(category.getName())) {
            throw new GenericException("Ya existe una categoria con ese nombre: " + category.getName());
        }
        //Si no existe, crea la categoria
        Categories categoriesEntity  = mapToEntity(category);
        Categories savedCategory  = categoryRepository.save(categoriesEntity);
        return mapToDTO(savedCategory);
    }

    @Override
    public List<CategoryDTO> listCategories() {
        //Devuelve listado de categorias entidad Categories
        List<Categories> caterogyEntity = categoryRepository.findAll();
        if (caterogyEntity.isEmpty()) {
            throw new ResourceNotFoundExceptions("No hay categorías registradas.");
        }

        return caterogyEntity.stream().map(this::mapToDTO).toList();
    }

    @Override
    public CategoryDTO updateCategory(int id, CategoryDTO categoryUpdate) {
        //Si no se encuentra el usuario devuelve la excepcion
        Categories cateogory = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Categoria no encontrada con ID = " + id));

        //Datos Actualizar
        cateogory.setName(categoryUpdate.getName());
        cateogory.setDescription(categoryUpdate.getDescription());
        //Actualiza el usuario
        Categories updatedCategory = categoryRepository.save(cateogory);
        return mapToDTO(updatedCategory);
    }

    @Override
    public CategoryDTO findCategoryById(int id) {
        Categories category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Categoria no encontrado con ID: " + id));
        return mapToDTO(category);
    }

    @Override
    public CategoryDTO deleteCategory(int id) {
        Categories category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Categoría no encontrada con ID: " + id));
        return mapToDTO(category);
    }
}
