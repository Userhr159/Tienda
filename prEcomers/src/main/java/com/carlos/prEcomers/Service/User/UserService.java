package com.carlos.prEcomers.Service.User;

import com.carlos.prEcomers.Domain.Dtos.User.UserCreateDTO;
import com.carlos.prEcomers.Domain.Dtos.User.UserDTO;
import com.carlos.prEcomers.Domain.Dtos.User.UserUpdateDTO;

import java.util.List;

public interface UserService {

    UserDTO create(UserCreateDTO dto);

    UserDTO getById(Long id);

    List<UserDTO> getAll();

    UserDTO update(Long id, UserUpdateDTO dto);

    void delete(Long id); // soft delete
}