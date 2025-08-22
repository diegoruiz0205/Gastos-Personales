package Control.Gastos.Personales.Controllers;

import Control.Gastos.Personales.DTOS.SavingsDTO;
import Control.Gastos.Personales.Entities.Savings;
import Control.Gastos.Personales.Exceptions.GenericException;
import Control.Gastos.Personales.Services.Impl.SavingServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/saving")
public class SavingsController {

    private SavingServiceImpl savingService;

    //Crear Ahorro
    @PostMapping("/create")
    public ResponseEntity<?> createSaving(@RequestBody SavingsDTO savingsDTO) {
        try{
            SavingsDTO savingsDTO1 = savingService.createSaving(savingsDTO);
            return new ResponseEntity<>(savingsDTO1, HttpStatus.CREATED);
        }catch(GenericException e){
            return new ResponseEntity<>("Error al crear Ahorro" + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    //listar Ahorro
    @GetMapping("/list")
    public ResponseEntity<List<SavingsDTO>> getAllSaving() {
        List<SavingsDTO> savingsDTOS = savingService.listSavings();
        return ResponseEntity.ok(savingsDTOS);
    }

    // Obtener Ahorro por ID
    @GetMapping("getSaving/{id}")
    public ResponseEntity<?> getSavingById(@PathVariable int id) {
        try {
            SavingsDTO savingsDTO = savingService.findSavingById(id);
            return ResponseEntity.ok(savingsDTO);
        } catch (GenericException ex) {
            return new ResponseEntity<>("Ahorro no encontrado: " + ex.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Actualizar Ahorro
    @PutMapping("update/{id}")
    public ResponseEntity<?> updateSaving(@PathVariable int id, @RequestBody SavingsDTO savingsDTO) {
        try {
            // Puedes mapear DTO a entidad o hacer ajuste en el service
            var savingUpdate = new Savings();
            savingUpdate.setName(savingsDTO.getName());
            savingUpdate.setAmount(savingsDTO.getAmount());
            savingUpdate.setDate(savingsDTO.getDate());

            SavingsDTO updated = savingService.updateSaving(id, savingUpdate);
            return ResponseEntity.ok(updated);
        } catch (Exception ex) {
            return new ResponseEntity<>("Error al actualizar Ahorro: " + ex.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Eliminar Ahorro
    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteSaving(@PathVariable int id) {
        try {
            savingService.deleteSavingById(id);
            return ResponseEntity.ok("Ahorro eliminado correctamente");
        } catch (Exception ex) {
            return new ResponseEntity<>("Error al eliminar la Ahorro: " + ex.getMessage(), HttpStatus.NOT_FOUND);
        }
    }


}
