package Control.Gastos.Personales.Controllers;

import Control.Gastos.Personales.DTOS.BudgetDTO;
import Control.Gastos.Personales.Services.Impl.BudgetServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budget")
public class BudgetController {

    @Autowired
    private BudgetServiceImpl budgetService;

    @PostMapping("/create")
    public ResponseEntity<?> crearPresupuesto(@RequestBody BudgetDTO budgetDTO) {
        try {
            BudgetDTO created = budgetService.createBudget(budgetDTO);
            return ResponseEntity.ok(created);
        } catch (Exception e) {
            return new ResponseEntity<>("Error al crear presupuesto" + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/list")
    public ResponseEntity<List<BudgetDTO>> listarPresupuestos() {
        return ResponseEntity.ok(budgetService.listBudget());
    }

    @GetMapping("getBudget/{id}")
    public ResponseEntity<?> obtenerPresupuesto(@PathVariable Integer id) {
        try {
            return ResponseEntity.ok(budgetService.findBudgetById(id));
        } catch (Exception e) {
            return new ResponseEntity<>("Gasto no encontrado: " + e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> actualizarPresupuesto(@PathVariable Integer id, @RequestBody BudgetDTO dto) {
        try {
            return ResponseEntity.ok(budgetService.updateBudget(id, dto));
        } catch (Exception e) {
            return new ResponseEntity<>("Error al actualizar Gastos: " + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> eliminarPresupuesto(@PathVariable Integer id) {
        try {
            budgetService.deleteBudget(id);
            return ResponseEntity.ok("Gasto eliminado correctamente");
        } catch (Exception e) {
            return new ResponseEntity<>("Error al eliminar el gasto: " + e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}
