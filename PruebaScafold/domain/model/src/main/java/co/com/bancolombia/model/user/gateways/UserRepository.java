package co.com.bancolombia.model.user.gateways;

import co.com.bancolombia.model.user.User;

import java.util.List;

public interface UserRepository {

    void saveUser(User user);
    List<User> getAllUser();
    User getUserByIdNumber(Long idNumber);
    User editUser(User user);
    void deleteUserByCorreo(String correo);
    boolean getUserByCorreo(String correo);
}
