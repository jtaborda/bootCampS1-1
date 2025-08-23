package co.com.bancolombia.api.dto;

import java.util.Date;

public record EditUserDto(String nombre,
                          String apellido,
                          Date fechaNacimiento,
                          Integer telefono,
                          String direccion,
                          String correo,
                          Long salario) {
}