package com.carlosrepo.SistemaEcomers.User.Service;

import com.carlosrepo.SistemaEcomers.User.Dto.UserCreateDTO;
import com.carlosrepo.SistemaEcomers.User.Dto.UserResponseDTO;
import com.carlosrepo.SistemaEcomers.User.Dto.UserUpdateDTO;

public interface UserService {

    UserResponseDTO create(UserCreateDTO dto);

    UserResponseDTO createByAdmin(UserCreateDTO dto, String role);

    UserResponseDTO update(Long id, UserUpdateDTO dto);

    void delete(Long id);
}
