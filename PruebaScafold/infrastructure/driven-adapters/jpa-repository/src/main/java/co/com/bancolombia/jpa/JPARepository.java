package co.com.bancolombia.jpa;

import co.com.bancolombia.jpa.entity.userEntity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

import java.math.BigInteger;
import java.util.Optional;

public interface JPARepository extends CrudRepository<userEntity, BigInteger>, QueryByExampleExecutor<userEntity> {

    Optional<userEntity>findById(Long idNumber);
    Optional<userEntity>findByCorreo(String correo);
}
