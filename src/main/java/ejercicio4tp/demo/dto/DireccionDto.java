package ejercicio4tp.demo.dto;


import jakarta.validation.constraints.*;
import lombok.Data;



@Data
public class DireccionDto {


    @NotBlank(message="Calle, dato obligatorio")
    @Size(min = 5, max = 150, message="La calle debe tener entre 5 y 150 caracteres")
    private String calle;

    @NotBlank(message="Ciudad, dato obligatorio")
    @Size(min = 3, max = 80, message="La Ciudad debe tener entre 3 y 80 caracteres")
    private String ciudad;

    @NotBlank(message = "Provincia, dato obligatorio")
    private String provincia;

    @Pattern(regexp = "\\d{4}", message = "El código postal debe tener exactamente 4 dígitos")
    private String codigoPostal;



}



