package com.example.demo.Service;
import com.example.demo.DTOs.UserRequestDTO;
import com.example.demo.DTOs.UserResponseDTO;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Mapper.UserMapper;
import com.example.demo.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public UserResponseDTO findingUserByID(Long id) {
        return userRepository.findById(id).map(UserMapper::toDTO).orElse(null);
    }


    public void createUser(UserRequestDTO userRequestDTO) {
        UserEntity userEntity = UserEntity.builder()
                .fullName(userRequestDTO.fullName())
                .email(userRequestDTO.email())
                .phoneNumber(userRequestDTO.phoneNumber())
                .cpf(userRequestDTO.cpf())
                .password(userRequestDTO.password())
                .build();
        userRepository.save(userEntity);
    }

    public void updateUser(UserRequestDTO userRequestDTO, Long id){

        UserEntity user= userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setFullName(userRequestDTO.fullName());
        user.setEmail(userRequestDTO.email());
        user.setPhoneNumber(userRequestDTO.phoneNumber());
        user.setCpf(userRequestDTO.cpf());
        user.setPassword(userRequestDTO.password());
        userRepository.save(user);
        }

    public void deleteUser(Long id){
        userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.deleteById(id);
    }
}



