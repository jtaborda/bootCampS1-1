package co.com.bancolombia.usecase.user;

import co.com.bancolombia.model.exception.EmailAlreadyExistsException;
import co.com.bancolombia.model.user.User;
import co.com.bancolombia.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class UserUseCase {

    private final UserRepository userRepository;


    public void saveUser(User user)
    {
        if (userRepository.getUserByCorreo(user.getCorreo())) {
            throw new EmailAlreadyExistsException("El correo ya está registrado: " + user.getCorreo());
        }
        userRepository.saveUser(user);
    }
    public List<User> getAllUser(){
        return userRepository.getAllUser();
    }
    public User getUserByIdNumber(Long idNumber){
        return userRepository.getUserByIdNumber(idNumber);
    }
    public void deleteUserByCorreo(String correo){
        userRepository.deleteUserByCorreo(correo);
    }
    public User editUser(User user){
        return userRepository.editUser(user);
    }

}
