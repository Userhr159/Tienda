package com.carlosrepo.SistemaEcomers.User.Controller;

import com.carlosrepo.SistemaEcomers.User.Dto.UserCreateDTO;
import com.carlosrepo.SistemaEcomers.User.Dto.UserResponseDTO;
import com.carlosrepo.SistemaEcomers.User.Dto.UserUpdateDTO;
import com.carlosrepo.SistemaEcomers.User.Service.UserService;
import jakarta.annotation.security.PermitAll;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Registro público (rol USER por defecto)
    @PostMapping("/register")
    @PermitAll
    public UserResponseDTO register(@RequestBody UserCreateDTO dto) {
        return userService.create(dto);
    }

    // SOLO ADMIN puede crear usuarios con cualquier rol
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin")
    public UserResponseDTO createByAdmin(
            @RequestBody UserCreateDTO dto,
            @RequestParam String role) {
        return userService.createByAdmin(dto, role);
    }

    // USER o ADMIN pueden actualizar
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    @PutMapping("/{id}")
    public UserResponseDTO update(
            @PathVariable Long id,
            @RequestBody UserUpdateDTO dto) {
        return userService.update(id, dto);
    }

    // SOLO ADMIN puede eliminar usuarios
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}

