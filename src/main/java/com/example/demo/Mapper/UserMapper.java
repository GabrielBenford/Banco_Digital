package com.example.demo.Mapper;

import com.example.demo.DTOs.UserResponseDTO;
import com.example.demo.Entity.UserEntity;

public class UserMapper {

    public static UserResponseDTO toDTO(UserEntity userEntity) {
        return new UserResponseDTO(userEntity.getFullName(), userEntity.getEmail(), userEntity.getPhoneNumber());
    }

}
