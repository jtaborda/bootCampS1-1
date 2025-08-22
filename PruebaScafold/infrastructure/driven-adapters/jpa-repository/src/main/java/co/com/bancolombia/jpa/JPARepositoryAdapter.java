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

@Repository
public class JPARepositoryAdapter extends AdapterOperations<User, userEntity, BigInteger, JPARepository>
 implements UserRepository
{

    public JPARepositoryAdapter(JPARepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, User.class));
    }


    @Override
    public void saveUser(User user) {
        repository.save(toData(user));
    }

    @Override
    public List<User> getAllUser()
    {
        return toList(repository.findAll());
    }

    @Override
    public User getUserByIdNumber(Long idNumber)
    {
        return toEntity(repository.findByIdNumber(idNumber).orElseThrow(UserNotFoundException::new));
    }

    @Override
    public User editUser(User user)
    {

        userEntity saveUser = repository.findByIdNumber(user.getIdNumber()).orElseThrow(UserNotFoundException::new);
        userEntity editUser = new userEntity(saveUser.getId(),user.getName(),user.getLastName(),user.getAge(),user.getIdType(),user.getIdNumber());//no es neceesarro geIdnumber

        return toEntity(repository.save(editUser));
    }

    @Override
    public void deleteUserById(Long idNumber) {
        userEntity user = repository.findByIdNumber(idNumber).orElseThrow(UserNotFoundException::new);
        repository.deleteById(user.getId());
    }

}
