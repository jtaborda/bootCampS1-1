package co.com.bancolombia.usecase.user;

import co.com.bancolombia.model.user.User;
import co.com.bancolombia.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class UserUseCase {

    private final UserRepository userRepository;

    // Aqui va la logica digamos si es mayo de edad
    // reglas de negocio minuto 1442
    public void saveUser(User user){
        userRepository.saveUser(user);
    }

    public List<User> getAllUser(){
        return userRepository.getAllUser();
    }

    public User getUserByIdNumber(Long idNumber){
        return userRepository.getUserByIdNumber(idNumber);
    }
    public void deleteUserById(Long idNumber){
        userRepository.deleteUserById(idNumber);
    }

    public User editUser(User user){
        return userRepository.editUser(user);
    }
}
