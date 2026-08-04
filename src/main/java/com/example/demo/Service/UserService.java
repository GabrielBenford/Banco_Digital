package com.example.demo.Service;
import com.example.demo.DTOs.UserRequestDTO;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Exeption.BusinessException;
import com.example.demo.Exeption.ConflictException;
import com.example.demo.Exeption.InaceptablebleAccount;
import com.example.demo.Mapper.UserMapper;
import com.example.demo.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void findingUserByID(Long id) {
        userRepository.findById(id).map(UserMapper::toDTO).orElseThrow(() -> new BusinessException("User not found"));
    }


    public void createUser(UserRequestDTO userRequestDTO) {
        UserEntity userEntity = UserEntity.builder()
                .fullName(userRequestDTO.fullName())
                .email(userRequestDTO.email())
                .phoneNumber(userRequestDTO.phoneNumber())
                .cpf(userRequestDTO.cpf())
                .password(passwordEncoder.encode(userRequestDTO.password()))
                .build();

        if (userRequestDTO.email().equals(userEntity.getEmail())) {
            throw new ConflictException("This email already exists");
        }
        if (userRequestDTO.cpf().equals(userEntity.getCpf())) {
            throw new ConflictException("This CPF already exists");
        }
        if (userRequestDTO.phoneNumber().equals(userEntity.getPhoneNumber())) {
            throw new ConflictException("This phone number already exists");
        }
        if (userRequestDTO.cpf().length() != 11) {
            throw new InaceptablebleAccount("CPF must have 11 digits");
        }
        if(userRequestDTO.password().length() < 6) {
            throw new InaceptablebleAccount("Password must have at least 6 characters");
        }
        if(userRequestDTO.phoneNumber().length() < 10 || userRequestDTO.phoneNumber().length() > 11) {
            throw new InaceptablebleAccount("Phone number must have 10 or 11 digits");

        }
        userRepository.save(userEntity);
    }

    public void updateUser(UserRequestDTO userRequestDTO, Long id) {

        UserEntity user = userRepository.findById(id).orElseThrow(() -> new BusinessException("User not found"));
        user.setFullName(userRequestDTO.fullName());
        user.setEmail(userRequestDTO.email());
        user.setPhoneNumber(userRequestDTO.phoneNumber());
        user.setCpf(userRequestDTO.cpf());
        user.setPassword(passwordEncoder.encode(userRequestDTO.password()));


        if (userRequestDTO.email().equals(user.getEmail())) {
            throw new ConflictException("This email already exists");
        }
        if (userRequestDTO.cpf().equals(user.getCpf())) {
            throw new ConflictException("This CPF already exists");
        }
        if (userRequestDTO.phoneNumber().equals(user.getPhoneNumber())) {
            throw new ConflictException("This phone number already exists");
        }
        if (userRequestDTO.cpf().length() != 11) {
            throw new InaceptablebleAccount("CPF must have 11 digits");
        }
        if(userRequestDTO.password().length() < 6) {
            throw new InaceptablebleAccount("Password must have at least 6 characters");
        }
        if(userRequestDTO.phoneNumber().length() < 10 || userRequestDTO.phoneNumber().length() > 11) {
            throw new InaceptablebleAccount("Phone number must have 10 or 11 digits");

        }

        userRepository.save(user);
    }


    public void deleteUser(Long id){
        userRepository.findById(id).orElseThrow(() -> new BusinessException("User not found"));
        userRepository.deleteById(id);
    }
}



