package Control.Gastos.Personales.Services.Impl;

import Control.Gastos.Personales.DTOS.BillDTO;
import Control.Gastos.Personales.Entities.Bills;
import Control.Gastos.Personales.Entities.Categories;
import Control.Gastos.Personales.Entities.Users;
import Control.Gastos.Personales.Exceptions.ResourceNotFoundExceptions;
import Control.Gastos.Personales.Repositories.BillRepository;
import Control.Gastos.Personales.Repositories.CategoryRepository;
import Control.Gastos.Personales.Repositories.UsersRepositories;
import Control.Gastos.Personales.Services.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BillServiceImpl implements BillService {

    @Autowired
    private BillRepository billRepository;
    @Autowired
    private CategoryRepository categoryRepository;
    @Autowired
    private UsersRepositories usersRepositories;

    private BillDTO mapToDTO(Bills bill) {
        return BillDTO.builder()
                .id(bill.getId())
                .description(bill.getDescription())
                .amount(bill.getAmount())
                .date(bill.getDate())
                .userId(bill.getUser_id().getUser_id())
                .categoryId(bill.getBills().getId())
                .build();
    }

    private Bills mapToEntity(BillDTO dto) {
        Users user = usersRepositories.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundExceptions("Usuario no encontrado"));

        Categories category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundExceptions("Categoría no encontrada"));

        return Bills.builder()
                .description(dto.getDescription())
                .amount(dto.getAmount())
                .date(dto.getDate())
                .user_id(user)
                .bills(category)
                .build();
    }


    @Override
    public BillDTO createBill(BillDTO billDTO) {
        Bills bill = mapToEntity(billDTO);
        // Asignar la fecha actual automáticamente
        bill.setDate(LocalDate.now());
        Bills savedBill = billRepository.save(bill);
        return mapToDTO(savedBill);
    }

    @Override
    public List<BillDTO> listBills() {
        //Devuelve listado de gastos entidad Bills
        List<Bills> billEntity = billRepository.findAll();
        if (billEntity.isEmpty()) {
            throw new ResourceNotFoundExceptions("No hay gastos registrados.");
        }

        return billEntity.stream().map(this::mapToDTO).toList();
    }

    @Override
    public BillDTO findBillById(int id) {
        Bills bill = billRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Gasto no encontrado con ID: " + id));
        return mapToDTO(bill);
    }

    @Override
    public BillDTO updateBill(int id, BillDTO billDTO) {
        Bills bill = billRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Gasto no encontrado con ID: " + id));

        bill.setDescription(billDTO.getDescription());
        bill.setAmount(billDTO.getAmount());
        // Asignar la fecha actual automáticamente
        bill.setDate(LocalDate.now());

        // Relaciones
        Users user = usersRepositories.findById(billDTO.getUserId())
                .orElseThrow(() -> new ResourceNotFoundExceptions("Usuario no encontrado"));
        Categories category = categoryRepository.findById(billDTO.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundExceptions("Categoría no encontrada"));

        bill.setUser_id(user);
        bill.setBills(category);

        return mapToDTO(billRepository.save(bill));
    }

    @Override
    public void deleteBill(int id) {
        if (!billRepository.existsById(id)) {
            throw new ResourceNotFoundExceptions("Gasto no encontrado con ID: " + id);
        }
        billRepository.deleteById(id);
    }
}
