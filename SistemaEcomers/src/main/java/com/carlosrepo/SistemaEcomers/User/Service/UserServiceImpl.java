package com.carlosrepo.SistemaEcomers.User.Service;

import com.carlosrepo.SistemaEcomers.Common.exception.BusinessException;
import com.carlosrepo.SistemaEcomers.User.Dto.UserCreateDTO;
import com.carlosrepo.SistemaEcomers.User.Dto.UserResponseDTO;
import com.carlosrepo.SistemaEcomers.User.Dto.UserUpdateDTO;
import com.carlosrepo.SistemaEcomers.User.Entity.RoleEntity;
import com.carlosrepo.SistemaEcomers.User.Entity.UserEntity;
import com.carlosrepo.SistemaEcomers.User.Mapper.UserMapper;
import com.carlosrepo.SistemaEcomers.User.Repository.RoleRepository;
import com.carlosrepo.SistemaEcomers.User.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDTO create(UserCreateDTO dto) {

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new BusinessException("El email ya está registrado");
        }

        UserEntity user = UserMapper.toEntity(dto);

        // Encriptar password
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        // Rol por defecto
        RoleEntity roleUser = roleRepository.findByNombre("ROLE_USER")
                .orElseThrow(() -> new BusinessException("Rol USER no existe"));

        user.setRole(roleUser);

        userRepository.save(user);
        return UserMapper.toDTO(user);
    }

    @Override
    public UserResponseDTO createByAdmin(UserCreateDTO dto, String role) {

        RoleEntity roleEntity = roleRepository.findByNombre(role)
                .orElseThrow(() -> new BusinessException("Rol no válido"));

        UserEntity user = UserMapper.toEntity(dto);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(roleEntity);

        userRepository.save(user);
        return UserMapper.toDTO(user);
    }

    @Override
    public UserResponseDTO update(Long id, UserUpdateDTO dto) {

        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Usuario no encontrado"));

        user.setNombre(dto.getNombre());

        if (dto.getRole() != null) {
            RoleEntity role = roleRepository.findByNombre(dto.getRole())
                    .orElseThrow(() -> new BusinessException("Rol inválido"));
            user.setRole(role);
        }

        userRepository.save(user);
        return UserMapper.toDTO(user);
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}
