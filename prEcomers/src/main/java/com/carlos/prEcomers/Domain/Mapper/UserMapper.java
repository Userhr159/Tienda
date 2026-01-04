package com.carlos.prEcomers.Domain.Mapper;

import com.carlos.prEcomers.Domain.Dtos.User.UserCreateDTO;
import com.carlos.prEcomers.Domain.Dtos.User.UserDTO;
import com.carlos.prEcomers.Domain.Dtos.User.UserUpdateDTO;
import com.carlos.prEcomers.Domain.Entity.RoleEntity;
import com.carlos.prEcomers.Domain.Entity.UserEntity;

import java.util.Set;
import java.util.stream.Collectors;

public class UserMapper {

    private UserMapper() {
        // Evita instanciación
    }

    // =========================
    // CREATE
    // =========================
    public static UserEntity toEntity(UserCreateDTO dto) {
        UserEntity user = new UserEntity();
        user.setNombre(dto.getNombre());
        user.setEmail(dto.getEmail());
        // password se setea en el SERVICE (encriptado)
        return user;
    }

    // =========================
    // ENTITY → DTO
    // =========================
    public static UserDTO toDTO(UserEntity entity) {
        UserDTO dto = new UserDTO();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setEmail(entity.getEmail());
        dto.setActivo(entity.getActivo());

        Set<String> roles = entity.getRoles()
                .stream()
                .map(RoleEntity::getNombre)
                .collect(Collectors.toSet());

        dto.setRoles(roles);
        return dto;
    }

    // =========================
    // UPDATE
    // =========================
    public static void updateEntity(UserUpdateDTO dto, UserEntity entity) {
        if (dto.getNombre() != null) {
            entity.setNombre(dto.getNombre());
        }
        if (dto.getEmail() != null) {
            entity.setEmail(dto.getEmail());
        }
        if (dto.getActivo() != null) {
            entity.setActivo(dto.getActivo());
        }
    }
}