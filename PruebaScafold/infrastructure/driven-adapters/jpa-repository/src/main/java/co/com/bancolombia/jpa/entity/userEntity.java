package co.com.bancolombia.jpa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigInteger;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class userEntity {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private BigInteger id;
    private String name;
    private String lastName;
    private Integer age;
    private Integer idType;
    @Column(unique = true)
    private Long idNumber;

}