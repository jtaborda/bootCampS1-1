package co.com.bancolombia.model.user;



import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class User
{

    private String nombre;
    private String apellido;
    private Date fechaNacimiento;
    private Integer telefono;
    private String direccion;
    private String correo;
    private Long salario;
}
