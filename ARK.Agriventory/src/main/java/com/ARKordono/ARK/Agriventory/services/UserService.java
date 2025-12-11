package com.project.service.user;

import com.project.dto.user.UserCreateDTO;
import com.project.dto.user.UserDTO;
import com.project.dto.user.UserLoginDTO;

import java.util.List;

public interface UserService {
    UserDTO createUser(UserCreateDTO dto);
    UserDTO login(UserLoginDTO dto);
    UserDTO getUserById(Long id);
    List<UserDTO> getAllUsers();
    void deleteUser(Long id);
}
