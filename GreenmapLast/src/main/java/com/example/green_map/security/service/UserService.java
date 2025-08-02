package com.example.green_map.security.service;


import com.example.green_map.mapper.UserMapper;
import com.example.green_map.security.DTO.UserDTO;
import com.example.green_map.security.entity.User;

import com.example.green_map.security.exceptions.UserNotFoundException;
import com.example.green_map.security.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;


    public User findUserByEmail(String email) {
        return userRepository.findByUsername(email)
                .orElseThrow(() -> new UserNotFoundException(email));
    }

    public List<User> listAllUsers() {
        return userRepository.findAll();
    }

    @Transactional
    public void deleteUser(String email) {
        userRepository.deleteByUsername(email);
    }

    public User updateUser(UserDTO newUserDTO) {
        User user = userRepository.findByUsername(newUserDTO.getEmail())
                .orElseThrow(() -> new UserNotFoundException(newUserDTO.getEmail()));

        userMapper.updateEntityFromDto(user, newUserDTO);

        return userRepository.save(user);
    }
}



