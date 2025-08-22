package Control.Gastos.Personales.Services.Impl;

import Control.Gastos.Personales.DTOS.MonthyIncomeDTO;
import Control.Gastos.Personales.Entities.MonthyIncome;
import Control.Gastos.Personales.Entities.Users;
import Control.Gastos.Personales.Exceptions.ResourceNotFoundExceptions;
import Control.Gastos.Personales.Repositories.MonthyIncomeRepository;
import Control.Gastos.Personales.Repositories.UsersRepositories;
import Control.Gastos.Personales.Services.MonthyIncomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class MonthyIncomeServiceImpl implements MonthyIncomeService {

    @Autowired
    private MonthyIncomeRepository monthyIncomeRepository;
    @Autowired
    private UsersRepositories usersRepositories;

    private MonthyIncomeDTO mapToDTO(MonthyIncome monthyIncome) {
        return MonthyIncomeDTO.builder()
                .id(monthyIncome.getId())
                .amount(monthyIncome.getAmount())
                .description(monthyIncome.getDescription())
                .date(monthyIncome.getDate())
                .userId(monthyIncome.getUser_id().getUser_id())
                .build();
    }
    private MonthyIncome mapToEntity(MonthyIncomeDTO dto) {
        Users user = usersRepositories.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundExceptions("Usuario no encontrado con ID: " + dto.getUserId()));

        return MonthyIncome.builder()
                .amount(dto.getAmount())
                .description(dto.getDescription())
                .date(dto.getDate())
                .user_id(user)
                .build();
    }


    @Override
    public MonthyIncomeDTO createMonthyIncome(MonthyIncomeDTO monthyIncomeDTO) {
        //Valida si ya existe la categoria
        /*if(monthyIncomeRepository.existsByName(Bills.getName())) {
            throw new GenericException("Ya existe una categoria con ese nombre: " + category.getName());
        }*/
        //Si no existe, crea la categoria
        MonthyIncome monthyIncome  = mapToEntity(monthyIncomeDTO);
        MonthyIncome savedmonthyIncome  = monthyIncomeRepository.save(monthyIncome);
        return mapToDTO(savedmonthyIncome);
    }

    @Override
    public List<MonthyIncomeDTO> listMonthyIncome() {
        //Devuelve listado de categorias entidad Categories
        List<MonthyIncome> monthyIncomeEntity = monthyIncomeRepository.findAll();
        if (monthyIncomeEntity.isEmpty()) {
            throw new ResourceNotFoundExceptions("No hay ingresos registradas.");
        }

        return monthyIncomeEntity.stream().map(this::mapToDTO).toList();
    }

    @Override
    public MonthyIncomeDTO updateMonthyIncome(int id, MonthyIncomeDTO monthyIncomeDTO) {
        //Si no se encuentra el usuario devuelve la excepcion
        MonthyIncome monthyIncome = monthyIncomeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Ingreso no encontrado con ID = " + id));

        //Datos Actualizar
        monthyIncome.setDescription(monthyIncomeDTO.getDescription());
        monthyIncome.setAmount(monthyIncomeDTO.getAmount());
        //Actualiza el usuario
        MonthyIncome updatedmonthyIncome = monthyIncomeRepository.save(monthyIncome);
        return mapToDTO(updatedmonthyIncome);
    }

    @Override
    public MonthyIncomeDTO findMonthyIncomeById(int id) {
        MonthyIncome monthyIncome = monthyIncomeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Categoria no encontrado con ID: " + id));
        return mapToDTO(monthyIncome);
    }

    @Override
    public MonthyIncomeDTO deleteMonthyIncome(int id) {
        MonthyIncome monthyIncome = monthyIncomeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Categoría no encontrada con ID: " + id));
        return mapToDTO(monthyIncome);
    }
}
