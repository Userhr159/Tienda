package com.carlosrepo.SistemaEcomers.User.Dto;

import lombok.Getter;
import lombok.Setter;
//dto para registro publico
@Getter
@Setter
public class UserCreateDTO {
    private String nombre;
    private String email;
    private String password;
}
