package ejercicio4tp.demo.dto;


import ejercicio4tp.demo.validation.OnCreate;
import ejercicio4tp.demo.validation.OnUpdate;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class SocioRequestDTO {
    @Valid
    @NotNull(message = "La direccion es obligatoria")
    private DireccionDto direccion;


    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "El nombre es obligatorio al crear un socio")
    private String nombre;

    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "El apellido es obligatorio al crear un socio")
    private String apellido;

    @NotBlank(groups = {OnCreate.class, OnUpdate.class}, message = "El DNI es obligatorio al crear un socio")
    private String dni;

    @NotBlank(groups = {OnCreate.class}, message = "El email es obligatorio al crear un socio")
    @Email(groups = {OnCreate.class, OnUpdate.class}, message = "Debe ser un email válido")
    private String email;

    @NotBlank(groups = OnCreate.class, message = "La contraseña es obligatoria")
    @Size(min = 8, groups = OnCreate.class, message = "La contraseña debe tener al menos 8 caracteres")
    private String password;

    @NotNull(groups = OnCreate.class, message = "La fecha de nacimiento es obligatoria")
    @Past(groups = {OnCreate.class, OnUpdate.class}, message = "La fecha debe ser en el pasado")
    private LocalDate fechaNacimiento;


}


