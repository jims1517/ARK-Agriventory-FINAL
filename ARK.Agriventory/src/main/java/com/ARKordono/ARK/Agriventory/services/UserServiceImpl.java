package com.project.service.user;

import com.project.dto.user.*;
import com.project.entity.User;
import com.project.repository.UserRepository;
import com.project.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    @Override
    public UserDTO createUser(UserCreateDTO dto) {
        User user = UserMapper.toEntity(dto);
        user.setPassword(encoder.encode(dto.getPassword()));
        return UserMapper.toDTO(repo.save(user));
    }

    @Override
    public UserDTO login(UserLoginDTO dto) {
        User user = repo.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!encoder.matches(dto.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return UserMapper.toDTO(user);
    }

    @Override
    public UserDTO getUserById(Long id) {
        return UserMapper.toDTO(
                repo.findById(id).orElseThrow(() -> new RuntimeException("User not found"))
        );
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return UserMapper.toDTOList(repo.findAll());
    }

    @Override
    public void deleteUser(Long id) {
        repo.deleteById(id);
    }
}
