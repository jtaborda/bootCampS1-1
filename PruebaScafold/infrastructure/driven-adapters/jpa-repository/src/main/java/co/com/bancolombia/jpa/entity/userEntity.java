package co.com.bancolombia.jpa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;
import java.util.Date;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class userEntity {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private BigInteger id;
    private String nombre;
    private String apellido;
    private  Date fechaNacimiento;
    private Integer telefono;
    private String direccion;
    private Long salario;
    @Column(unique = true)
    private String correo;
}