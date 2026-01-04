package com.carlos.prEcomers.Controllers;

import com.carlos.prEcomers.Domain.Dtos.User.UserCreateDTO;
import com.carlos.prEcomers.Domain.Dtos.User.UserDTO;
import com.carlos.prEcomers.Domain.Dtos.User.UserUpdateDTO;
import com.carlos.prEcomers.Service.User.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ======================
    // CREAR USUARIO
    // ======================
    @PostMapping
    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserCreateDTO dto) {
        UserDTO created = userService.create(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    // ======================
    // OBTENER USUARIO POR ID
    // ======================
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) {
        UserDTO user = userService.getById(id);
        return ResponseEntity.ok(user);
    }

    // ======================
    // LISTAR TODOS LOS USUARIOS
    // ======================
    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<UserDTO> users = userService.getAll();
        return ResponseEntity.ok(users);
    }

    // ======================
    // ACTUALIZAR USUARIO
    // ======================
    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id,
                                              @Valid @RequestBody UserUpdateDTO dto) {
        UserDTO updated = userService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    // ======================
    // ELIMINAR USUARIO (SOFT)
    // ======================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}