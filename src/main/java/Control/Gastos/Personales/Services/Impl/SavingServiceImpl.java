package Control.Gastos.Personales.Services.Impl;

import Control.Gastos.Personales.DTOS.SavingsDTO;
import Control.Gastos.Personales.Entities.Savings;
import Control.Gastos.Personales.Entities.Users;
import Control.Gastos.Personales.Exceptions.ResourceNotFoundExceptions;
import Control.Gastos.Personales.Repositories.SavingRepository;
import Control.Gastos.Personales.Repositories.UsersRepositories;
import Control.Gastos.Personales.Services.SavingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SavingServiceImpl implements SavingService {

    @Autowired
    private SavingRepository savingRepository;

    @Autowired
    private UsersRepositories usersRepositories;

    private SavingsDTO mapToDTO(Savings savings) {
        return SavingsDTO.builder()
                .id(savings.getId())
                .name(savings.getName())
                .amount(savings.getAmount())
                .date(savings.getDate())
                .userId(savings.getUser_id().getUser_id())
                .build();
    }

    private Savings mapToEntity(SavingsDTO dto) {
        Users user = usersRepositories.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundExceptions("Usuario no encontrado con id: " + dto.getUserId()));

        return Savings.builder()
                .name(dto.getName())
                .amount(dto.getAmount())
                .date(dto.getDate())
                .user_id(user)
                .build();
    }

    @Override
    public SavingsDTO createSaving(SavingsDTO savingsDTO) {
        Savings savings = mapToEntity(savingsDTO);
        Savings saved = savingRepository.save(savings);
        return mapToDTO(saved);
    }

    @Override
    public List<SavingsDTO> listSavings() {
        return savingRepository.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @Override
    public SavingsDTO updateSaving(int id, Savings savingUpdate) {
        Savings savingsExisting = savingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Ahorro no encontrado con id: " + id));

        savingsExisting.setName(savingUpdate.getName());
        savingsExisting.setAmount(savingUpdate.getAmount());
        savingsExisting.setDate(savingUpdate.getDate());
        savingsExisting.setUser_id(
                usersRepositories.findById(savingUpdate.getUser_id().getUser_id())
                        .orElseThrow(() -> new ResourceNotFoundExceptions("Usuario no encontrado con id: " + savingUpdate.getUser_id().getUser_id()))
        );

        return mapToDTO(savingRepository.save(savingsExisting));
    }

    @Override
    public SavingsDTO findSavingById(int id) {
        Savings saving = savingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Ahorro no encontrado con id: " + id));
        return mapToDTO(saving);
    }

    @Override
    public void deleteSavingById(int id) {
        Savings saving = savingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Ahorro no encontrado con id: " + id));
        savingRepository.delete(saving);
    }
}
