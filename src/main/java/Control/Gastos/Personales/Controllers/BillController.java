package Control.Gastos.Personales.Controllers;

import Control.Gastos.Personales.DTOS.BillDTO;
import Control.Gastos.Personales.Entities.Bills;
import Control.Gastos.Personales.Services.Impl.BillServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bills")
public class BillController {

    @Autowired
    private BillServiceImpl billService;

    //Crear Gastos
    @PostMapping("/create")
    public ResponseEntity<?> createBill(@RequestBody BillDTO billDTO) {
        try{
            BillDTO createdBill = billService.createBill(billDTO);
            return new ResponseEntity<>(createdBill, HttpStatus.CREATED);
        }catch(Exception e){
            return new ResponseEntity<>("Error al crear gastos" + e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    //listar Gastos
    @GetMapping("/list")
    public ResponseEntity<List<BillDTO>> getAllBills() {
        List<BillDTO> bills = billService.listBills();
        return ResponseEntity.ok(bills);
    }

    // Obtener gastos por ID
    @GetMapping("getBill/{id}")
    public ResponseEntity<?> getBillById(@PathVariable int id) {
        try {
            BillDTO bill = billService.findBillById(id);
            return ResponseEntity.ok(bill);
        } catch (Exception ex) {
            return new ResponseEntity<>("Gasto no encontrado: " + ex.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // Actualizar Gastos
    @PutMapping("update/{id}")
    public ResponseEntity<?> updateBill(@PathVariable int id, @RequestBody BillDTO billDTO) {
        try {
            // Puedes mapear DTO a entidad o hacer ajuste en el service
            var billUpdate = new Bills();
            billUpdate.setDescription(billDTO.getDescription());
            billUpdate.setAmount(billDTO.getAmount());

            BillDTO updatedBill = billService.updateBill(id, billDTO);
            return ResponseEntity.ok(updatedBill);
        } catch (Exception ex) {
            return new ResponseEntity<>("Error al actualizar Gastos: " + ex.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    // Eliminar gastos
    @DeleteMapping("delete/{id}")
    public ResponseEntity<?> deleteBill(@PathVariable int id) {
        try {
            billService.deleteBill(id);
            return ResponseEntity.ok("Gasto eliminado correctamente");
        } catch (Exception ex) {
            return new ResponseEntity<>("Error al eliminar el gasto: " + ex.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

}
