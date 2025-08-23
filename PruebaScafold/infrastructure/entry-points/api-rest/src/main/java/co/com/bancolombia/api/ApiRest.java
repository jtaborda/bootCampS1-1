package co.com.bancolombia.api;
import co.com.bancolombia.api.dto.CreateUserDto;
import co.com.bancolombia.api.dto.EditUserDto;
import co.com.bancolombia.api.dto.UserDto;
import co.com.bancolombia.api.mapper.UserDTOMapper;
import co.com.bancolombia.usecase.user.UserUseCase;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/user", produces = MediaType.APPLICATION_JSON_VALUE)
@AllArgsConstructor
public class ApiRest {

    private final UserUseCase userUseCase;
    private final UserDTOMapper userMapper ;

    @PostMapping
    public ResponseEntity<Void> createUser(@Valid @RequestBody CreateUserDto createUserDTO) {
        userUseCase.saveUser(userMapper.toModel(createUserDTO));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping()
    public ResponseEntity<List<UserDto>> getAllUser(){
        return ResponseEntity.ok(userMapper.toResponseList (userUseCase.getAllUser()));
    }

    @GetMapping(path= "/{idNumber}")
    public ResponseEntity<UserDto> getByIdNumber(@PathVariable (name= "idNumber")long idNumber){
        return ResponseEntity.ok(userMapper.toResponse(userUseCase.getUserByIdNumber(idNumber)));
    }

    @PutMapping
    public ResponseEntity<UserDto> editUser(@RequestBody EditUserDto user){
        return ResponseEntity.ok(userMapper.toResponse(userUseCase.editUser(userMapper.toDTO(user))));
    }

    @DeleteMapping(path="/{correo}")
    public ResponseEntity<Void> deleteUser(@PathVariable (name= "correo") String correo){
        userUseCase.deleteUserByCorreo(correo);
        return ResponseEntity.ok().build();
    }
}
