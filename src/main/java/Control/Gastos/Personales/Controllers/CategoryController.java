package Control.Gastos.Personales.Controllers;

import Control.Gastos.Personales.DTOS.CategoryDTO;
import Control.Gastos.Personales.Entities.Categories;
import Control.Gastos.Personales.Services.Impl.CategoryServiceImpl;
import Control.Gastos.Personales.Utils.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    @Autowired
    private CategoryServiceImpl categoryServiceImpl;

    //Crear categoria
    @PostMapping("/create")
    public ResponseEntity<?> createCategory(@RequestBody CategoryDTO category) {
        try{
            CategoryDTO createdCategory = categoryServiceImpl.createCategory(category);
            return new ResponseEntity<>(createdCategory, HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>("Error al crear categoria" + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    //listar categorias
    @GetMapping("/list")
    public ResponseEntity<List<CategoryDTO>> getAllCategories() {
        List<CategoryDTO> categories = categoryServiceImpl.listCategories();
        return ResponseEntity.ok(categories);
    }

    // Obtener categoria por ID
    @GetMapping("getCategory/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable int id) {
        try {
            CategoryDTO category = categoryServiceImpl.findCategoryById(id);
            return ResponseEntity.ok(category);
        } catch (Exception ex) {
            return new ResponseEntity<>("Categoria no encontrado: " + ex.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // Actualizar categoria
    @PutMapping("update/{id}")
    public ResponseEntity<?> updateCategory(@PathVariable int id, @RequestBody CategoryDTO categoryDTO) {
        try {
            // Puedes mapear DTO a entidad o hacer ajuste en el service
            var categoryUpdate = new Categories();
            categoryUpdate.setName(categoryDTO.getName());
            categoryUpdate.setDescription(categoryDTO.getDescription());

            CategoryDTO updated = categoryServiceImpl.updateCategory(id, categoryDTO);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            return new ResponseEntity<>("Error al actualizar usuario: " + ex.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Eliminar usuario
    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable int id) {
        try {
            categoryServiceImpl.deleteCategory(id);
            return ResponseEntity.ok("Categoria eliminada correctamente");
        } catch (Exception ex) {
            return new ResponseEntity<>("Error al eliminar la categoria: " + ex.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}
