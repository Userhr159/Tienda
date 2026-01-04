package com.carlos.prEcomers.Domain.Dtos.User;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
//DTOS PARA MODIFICAR
@Getter
@Setter
public class UserUpdateDTO {

    @Size(max = 150)
    private String nombre;

    @Email
    @Size(max = 100)
    private String email;

    private Boolean activo;
}