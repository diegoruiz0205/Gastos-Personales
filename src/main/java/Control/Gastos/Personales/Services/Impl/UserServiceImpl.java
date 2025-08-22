package Control.Gastos.Personales.Services.Impl;

import Control.Gastos.Personales.DTOS.AuthRequest;
import Control.Gastos.Personales.Entities.Users;
import Control.Gastos.Personales.Exceptions.GenericException;
import Control.Gastos.Personales.Exceptions.ResourceNotFoundExceptions;
import Control.Gastos.Personales.Repositories.UsersRepositories;
import Control.Gastos.Personales.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class UserServiceImpl implements UserService, UserDetailsService {

    @Autowired
    private UsersRepositories usersRepositories;





    // Convertir de entidad a DTO (para retornar al cliente)
    private AuthRequest mapToDTO(Users user) {
        return AuthRequest.builder()
                .name(user.getName())
                .email(user.getEmail())
                .password(user.getPassword())
                .build();
    }

    // Convertir de DTO a entidad (para guardar en BD)
    private Users mapToEntity(AuthRequest dto) {
        Users user = new Users();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        return user;
    }

    @Override
    public AuthRequest createUser(AuthRequest user) {
        //Valida si ya existe el correo
        if(usersRepositories.existsByEmail(user.getEmail())) {
            throw new GenericException("Ya existe un usuario con el correo: " + user.getEmail());
        }
        //Si no existe, crea el usuario
        Users userEntity  = mapToEntity(user);
        Users savedUser  = usersRepositories.save(userEntity);
        return mapToDTO(savedUser);
    }

    @Override
    public List<AuthRequest> listUsers() {
        //Devuelve listado de usuarios entidad Users
        List<Users> usersEntities = usersRepositories.findAll();
        if (usersEntities.isEmpty()) {
            throw new ResourceNotFoundExceptions("No hay usuarios registrados.");
        }
        return usersEntities.stream().map(this::mapToDTO).toList();
    }

    @Override
    public AuthRequest updateUser(int id, Users userUpdate) {
        //Si no se encuentra el usuario devuelve la excepcion
        Users user = usersRepositories.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Usuario no encontrado con ID = " + id));

        //Datos Actualizar
        user.setName(userUpdate.getName());
        user.setEmail(userUpdate.getEmail());
        user.setPassword(userUpdate.getPassword());
        //Actualiza el usuario
        Users UpdatedUser = usersRepositories.save(user);
        return mapToDTO(UpdatedUser);
    }

    @Override
    public AuthRequest findUserById(int id) {
        Users user = usersRepositories.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Usuario no encontrado con ID: " + id));
        return mapToDTO(user);
    }

    @Override
    public AuthRequest findUserByEmail(String email) {
        Users user = usersRepositories.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Usuario no encontrado con correo: " + email));
        return mapToDTO(user);
    }

    @Override
    public void deleteUserById(int id) {
        Users user = usersRepositories.findById(id)
                .orElseThrow(() -> new ResourceNotFoundExceptions("Usuario no encontrado con ID: " + id));
        usersRepositories.delete(user);
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return usersRepositories.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("No se encontró el usuario: " + email));
    }
}
