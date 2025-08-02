package com.example.green_map.mapper;


import com.example.green_map.security.DTO.UserDTO;
import com.example.green_map.security.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toEntity(UserDTO dto) {
        if (dto == null) {
            return null;
        }

        User user = new User();
        user.setUsername(dto.getEmail());
        user.setRole(dto.getRole());

        return user;
    }

    @Override
    public UserDTO toResponse(User entity) {
        if (entity == null) {
            return null;
        }

        UserDTO dto = new UserDTO();

        dto.setEmail(entity.getUsername());
        dto.setRole(entity.getRole());

        return dto;
    }

    @Override
    public void updateEntityFromDto(User entity, UserDTO dto) {
        if (entity == null || dto == null) {
            return;
        }

        entity.setRole(dto.getRole());

    }
}
