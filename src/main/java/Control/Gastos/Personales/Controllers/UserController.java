package Control.Gastos.Personales.Controllers;

import Control.Gastos.Personales.DTOS.AuthRequest;
import Control.Gastos.Personales.DTOS.AuthResponse;
import Control.Gastos.Personales.Entities.Role;
import Control.Gastos.Personales.Entities.Users;
import Control.Gastos.Personales.Exceptions.GenericException;
import Control.Gastos.Personales.Exceptions.ResourceNotFoundExceptions;
import Control.Gastos.Personales.Repositories.RoleRepository;
import Control.Gastos.Personales.Repositories.UsersRepositories;
import Control.Gastos.Personales.Services.Impl.JwtService;
import Control.Gastos.Personales.Services.Impl.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserServiceImpl userServiceImpl;


    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UsersRepositories userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private RoleRepository roleRepository;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody AuthRequest request) {

        Set<Role> userRoles = new HashSet<>();

        for (String roleName : request.getRoles()) {
            Role role = roleRepository.findByName(Role.RoleName.valueOf(roleName))
                    .orElseThrow(() -> new RuntimeException("Rol no encontrado: " + roleName));
            userRoles.add(role);
        }


        Users user = Users.builder()
                .email(request.getEmail())
                .name(request.getName()) // puedes cambiar esto
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(userRoles)
                .build();

        userRepository.save(user);
        return ResponseEntity.ok("Usuario registrado correctamente");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        var user = userRepository.findByEmail(request.getEmail()).orElseThrow();
        var jwt = jwtService.generateToken(user);

        return ResponseEntity.ok(new AuthResponse(jwt));
    }





    //Crear usuarios
    @PostMapping("/create")
    public ResponseEntity<?> createUser(@RequestBody AuthRequest user) {
        if (user.getEmail().isEmpty() || user.getName().isEmpty() || user.getPassword().isEmpty()) {
            throw new GenericException("Campos obligatorios");
        }
        AuthRequest createdUser = userServiceImpl.createUser(user);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    //Obtener listado de usuarios
    @GetMapping("/list")
    public ResponseEntity<List<AuthRequest>> getAllUsers() {
        List<AuthRequest> users = userServiceImpl.listUsers();

        if (users == null || users.isEmpty()) {
            throw new ResourceNotFoundExceptions("No se encontraron usuarios registrados");
        }
        return ResponseEntity.ok(users);
    }

    // Obtener usuario por ID
    @GetMapping("getUser/{id}")
    public ResponseEntity<AuthRequest> getUserById(@PathVariable int id) {
        AuthRequest user = userServiceImpl.findUserById(id);

        if (user == null) {
            throw new ResourceNotFoundExceptions("Usuario con ID " + id + " no encontrado");
        }

        return ResponseEntity.ok(user);
    }

    // Actualizar usuario
    @PutMapping("update/{id}")
    public ResponseEntity<AuthRequest> updateUser(@PathVariable int id, @RequestBody AuthRequest userDTO) {

        // Validación de entrada
        if (userDTO == null) {
            throw new GenericException("El cuerpo de la petición no puede estar vacío");
        }
        var userUpdate = new Users();
        userUpdate.setName(userDTO.getName());
        userUpdate.setEmail(userDTO.getEmail());
        userUpdate.setPassword(userDTO.getPassword());
        AuthRequest updated = userServiceImpl.updateUser(id, userUpdate);

        if (updated == null) {
            throw new ResourceNotFoundExceptions("No se pudo actualizar, usuario con ID " + id + " no encontrado");
        }
        return ResponseEntity.ok(updated);
    }

    // Eliminar usuario
    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id) {
        userServiceImpl.deleteUserById(id); // Lanza excepción si no existe
        return ResponseEntity.ok("Usuario eliminado correctamente");
    }



}
