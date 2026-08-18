package com.example.demo.Mapper;

import com.example.demo.DTOs.Response.UserResponseDTO;
import com.example.demo.Entity.UserEntity;

public class UserMapper {

    public static UserResponseDTO toDTO(UserEntity userEntity) {
        return new UserResponseDTO(userEntity.getId(), userEntity.getFullName(), userEntity.getEmail(), userEntity.getPhoneNumber());
    }

}
