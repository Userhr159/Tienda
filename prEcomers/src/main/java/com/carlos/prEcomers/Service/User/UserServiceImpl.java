package com.carlos.prEcomers.Service.User;

import com.carlos.prEcomers.Domain.Dtos.User.UserCreateDTO;
import com.carlos.prEcomers.Domain.Dtos.User.UserDTO;
import com.carlos.prEcomers.Domain.Dtos.User.UserUpdateDTO;
import com.carlos.prEcomers.Domain.Entity.RoleEntity;
import com.carlos.prEcomers.Domain.Entity.UserEntity;
import com.carlos.prEcomers.Domain.Mapper.UserMapper;
import com.carlos.prEcomers.Domain.Repository.RoleRepository;
import com.carlos.prEcomers.Domain.Repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ======================
    // CREATE
    // ======================
    @Override
    public UserDTO create(UserCreateDTO dto) {

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }

        UserEntity user = UserMapper.toEntity(dto);

        // Encriptar password
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        // Rol por defecto
        RoleEntity roleUser = roleRepository.findByNombre("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Rol ROLE_USER no existe"));

        user.getRoles().add(roleUser);

        return UserMapper.toDTO(userRepository.save(user));
    }

    // ======================
    // GET BY ID
    // ======================
    @Override
    public UserDTO getById(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return UserMapper.toDTO(user);
    }

    // ======================
    // GET ALL
    // ======================
    @Override
    public List<UserDTO> getAll() {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }

    // ======================
    // UPDATE
    // ======================
    @Override
    public UserDTO update(Long id, UserUpdateDTO dto) {

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (dto.getEmail() != null &&
                !dto.getEmail().equals(user.getEmail()) &&
                userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("El email ya está en uso");
        }

        UserMapper.updateEntity(dto, user);

        return UserMapper.toDTO(userRepository.save(user));
    }

    // ======================
    // DELETE (SOFT)
    // ======================
    @Override
    public void delete(Long id) {

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        user.setActivo(false);
        userRepository.save(user);
    }
}