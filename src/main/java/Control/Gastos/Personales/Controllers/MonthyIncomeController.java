package Control.Gastos.Personales.Controllers;

import Control.Gastos.Personales.DTOS.CategoryDTO;
import Control.Gastos.Personales.DTOS.MonthyIncomeDTO;
import Control.Gastos.Personales.Entities.Categories;
import Control.Gastos.Personales.Entities.MonthyIncome;
import Control.Gastos.Personales.Exceptions.GenericException;
import Control.Gastos.Personales.Services.Impl.MonthyIncomeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/income")
public class MonthyIncomeController {

    @Autowired
    private MonthyIncomeServiceImpl monthyIncomeService;

    //Crear Ingreso
    @PostMapping("/create")
    public ResponseEntity<?> createIncome(@RequestBody MonthyIncomeDTO monthyIncomeDTO) {
        try{
            MonthyIncomeDTO monthyIncome = monthyIncomeService.createMonthyIncome(monthyIncomeDTO);
            return new ResponseEntity<>(monthyIncome, HttpStatus.CREATED);
        }catch(GenericException e){
            return new ResponseEntity<>("Error al crear ingreso" + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    //listar ingresos
    @GetMapping("/list")
    public ResponseEntity<List<MonthyIncomeDTO>> getAllIncome() {
        List<MonthyIncomeDTO> monthyIncomeDTO = monthyIncomeService.listMonthyIncome();
        return ResponseEntity.ok(monthyIncomeDTO);
    }

    // Obtener ingreso por ID
    @GetMapping("getIncome/{id}")
    public ResponseEntity<?> getIncomeById(@PathVariable int id) {
        try {
            MonthyIncomeDTO monthyIncomeDTO = monthyIncomeService.findMonthyIncomeById(id);
            return ResponseEntity.ok(monthyIncomeDTO);
        } catch (GenericException ex) {
            return new ResponseEntity<>("Ingreso no encontrado: " + ex.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Actualizar Ingreso
    @PutMapping("update/{id}")
    public ResponseEntity<?> updateIncome(@PathVariable int id, @RequestBody MonthyIncomeDTO monthyIncomeDTO) {
        try {
            // Puedes mapear DTO a entidad o hacer ajuste en el service
            var monthyIncomeUpdate = new MonthyIncome();
            monthyIncomeUpdate.setDescription(monthyIncomeDTO.getDescription());
            monthyIncomeUpdate.setAmount(monthyIncomeDTO.getAmount());

            MonthyIncomeDTO updated = monthyIncomeService.updateMonthyIncome(id, monthyIncomeDTO);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            return new ResponseEntity<>("Error al actualizar ingreso: " + ex.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Eliminar Ingreso
    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteIncome(@PathVariable int id) {
        try {
            monthyIncomeService.deleteMonthyIncome(id);
            return ResponseEntity.ok("Ingreso eliminado correctamente");
        } catch (Exception ex) {
            return new ResponseEntity<>("Error al eliminar la ingreso: " + ex.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

}
