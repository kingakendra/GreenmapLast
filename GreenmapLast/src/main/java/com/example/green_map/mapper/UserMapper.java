package com.example.green_map.mapper;


import com.example.green_map.security.DTO.UserDTO;
import com.example.green_map.security.entity.User;


public interface UserMapper {
    User toEntity(UserDTO dto);

    UserDTO toResponse(User entity);

    void updateEntityFromDto(User entity, UserDTO dto);
}

