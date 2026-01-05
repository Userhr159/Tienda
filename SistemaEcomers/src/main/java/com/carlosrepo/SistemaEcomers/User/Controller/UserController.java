package com.carlosrepo.SistemaEcomers.User.Controller;

import com.carlosrepo.SistemaEcomers.User.Dto.UserCreateDTO;
import com.carlosrepo.SistemaEcomers.User.Dto.UserResponseDTO;
import com.carlosrepo.SistemaEcomers.User.Dto.UserUpdateDTO;
import com.carlosrepo.SistemaEcomers.User.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Registro público
    @PostMapping("/register")
    public UserResponseDTO register(@RequestBody UserCreateDTO dto) {
        return userService.create(dto);
    }

    // Solo ADMIN
    @PostMapping("/admin")
    public UserResponseDTO createByAdmin(
            @RequestBody UserCreateDTO dto,
            @RequestParam String role) {
        return userService.createByAdmin(dto, role);
    }

    @PutMapping("/{id}")
    public UserResponseDTO update(
            @PathVariable Long id,
            @RequestBody UserUpdateDTO dto) {
        return userService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}
