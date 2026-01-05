package com.carlosrepo.SistemaEcomers.User.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDTO {
    private Long id;
    private String nombre;
    private String email;
    private String role;
}
