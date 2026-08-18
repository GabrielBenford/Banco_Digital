package com.example.demo.Service;

import com.example.demo.DTOs.Request.UserRequestDTO;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
@ExtendWith(MockitoExtension.class)
class UserServiceTest {


    @InjectMocks
    UserService userService;

    @Mock
    UserRepository userRepository;

    @Mock
    PasswordEncoder passwordEncoder;


    @Test
     void findingUserByIDTest() {


        UserEntity userEntity = UserEntity.builder()
                .id(1L)
                .fullName("John Doe")
                .email("john.doe@example.com")
                .build();
        Mockito.when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));
        userService.findingUserByID(1L);
        assertNotNull(userEntity);
    }

    @Test
    void createUserTest() {
        UserEntity userEntity=UserEntity.builder()
                .id(1L)
                .fullName("John Doe")
                .email("john.doe@example.com")
                .build();

        assertNotNull(userEntity);
        assertEquals("John Doe", userEntity.getFullName());
        assertEquals("john.doe@example.com", userEntity.getEmail());

    }

    @Test
    void updateUserTest() {
        Mockito.when(passwordEncoder.encode(Mockito.anyString())).thenReturn("encoded");
        Mockito.when(userRepository.save(Mockito.any(UserEntity.class))).thenReturn(new UserEntity());
        UserEntity userEntity = UserEntity.builder()
                .id(1L)
                .fullName("John Doe")
                .email("john.doe@example.com")
                .build();

        Mockito.when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));

        UserRequestDTO userRequestDTO = new UserRequestDTO("Gabriel Loureiro", "gabriel.loureiro@example.com", "1234567890", "12345678901", "password");
        userService.updateUser(userRequestDTO, 1L);
        assertEquals("Gabriel Loureiro", userEntity.getFullName());


    }
    @Test
    void deleteUserTest() {
        UserEntity userEntity = UserEntity.builder()
                .id(1L)
                .fullName("John Doe")
                .email("john.doe@example.com")
                .build();
        Mockito.when(userRepository.findById(1L)).thenReturn(Optional.of(userEntity));
        userService.deleteUser(1L);
        Mockito.verify(userRepository, Mockito.times(1)).deleteById(1L);
    }
}