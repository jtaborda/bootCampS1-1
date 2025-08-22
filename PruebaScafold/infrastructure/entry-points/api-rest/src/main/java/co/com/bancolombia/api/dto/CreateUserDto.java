package co.com.bancolombia.api.dto;

public record CreateUserDto(String name, String lastName, Integer idType, Integer age,Long idNumber) {
}