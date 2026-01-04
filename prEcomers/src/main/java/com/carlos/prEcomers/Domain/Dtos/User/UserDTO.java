package com.carlos.prEcomers.Domain.Dtos.User;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter

//PARA DEVOLVER USURAIO(LEER) GET
public class UserDTO {

    private Long id;
    private String nombre;
    private String email;
    private Boolean activo;
    private Set<String> roles;
}