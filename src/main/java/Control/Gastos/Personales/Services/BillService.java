package Control.Gastos.Personales.Services;

import Control.Gastos.Personales.DTOS.BillDTO;

import java.util.List;

public interface BillService {
    BillDTO createBill(BillDTO billDTO);
    List<BillDTO> listBills();
    BillDTO findBillById(int id);
    BillDTO updateBill(int id,BillDTO billDTO);
    void deleteBill(int id);
}
