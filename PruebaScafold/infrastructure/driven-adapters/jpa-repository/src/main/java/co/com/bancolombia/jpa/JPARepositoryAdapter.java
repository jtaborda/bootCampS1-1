package co.com.bancolombia.jpa;

import co.com.bancolombia.jpa.entity.userEntity;
import co.com.bancolombia.jpa.helper.AdapterOperations;
import co.com.bancolombia.model.user.User;
import co.com.bancolombia.model.user.gateways.UserRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import co.com.bancolombia.jpa.exception.UserNotFoundException;
import java.math.BigInteger;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Repository
public class JPARepositoryAdapter extends AdapterOperations<User, userEntity, BigInteger, JPARepository>
 implements UserRepository
{

    private static final Logger log = LoggerFactory.getLogger(JPARepositoryAdapter.class);


    public JPARepositoryAdapter(JPARepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, User.class));
    }

    @Override
    public void saveUser(User user) {
        log.info("**************En JpaRepository saveUser**************");
          repository.save(toData(user));
        log.info("**************Guardo Usuario*****************");
    }

    @Override
    public List<User> getAllUser()
    {
        return toList(repository.findAll());
    }

    @Override
    public User getUserByIdNumber(Long idNumber)
    {
        return toEntity(repository.findById(idNumber).orElseThrow(UserNotFoundException::new));
    }

    @Override
    public User editUser(User user)
    {

        userEntity saveUser = repository.findByCorreo(user.getCorreo()).orElseThrow(UserNotFoundException::new);
        userEntity editUser = new userEntity(saveUser.getId(),user.getNombre(),user.getApellido(),user.getFechaNacimiento(),
                user.getTelefono(),user.getDireccion(),user.getSalario(),user.getCorreo());//no es neceesarro geIdnumber

        return toEntity(repository.save(editUser));
    }

    @Override
    public void deleteUserByCorreo(String correo)
    {
        userEntity user = repository.findByCorreo(correo).orElseThrow(UserNotFoundException::new);
        repository.deleteById(user.getId());
    }

    @Override
    public boolean getUserByCorreo(String correo) {
        return repository.findByCorreo(correo).isPresent();
    }
}
