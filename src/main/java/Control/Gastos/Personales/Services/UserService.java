package Control.Gastos.Personales.Services;

import Control.Gastos.Personales.DTOS.AuthRequest;
import Control.Gastos.Personales.Entities.Users;

import java.util.List;

public interface UserService {
    AuthRequest createUser(AuthRequest user);
    List<AuthRequest> listUsers();
    AuthRequest updateUser(int id, Users userUpdate);
    AuthRequest findUserById(int id);
    AuthRequest findUserByEmail(String email);
    void deleteUserById(int id);

}
