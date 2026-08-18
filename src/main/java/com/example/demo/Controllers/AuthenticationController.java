package com.example.demo.Controllers;


import com.example.demo.DTOs.Request.LoginDTO;
import com.example.demo.DTOs.Request.UserRequestDTO;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Service.TokenService;
import com.example.demo.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v5/auth")
public class AuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final UserService userService;


    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginDTO loginDTO) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDTO.email(), loginDTO.password()));

        var token = tokenService.generateToken((UserEntity) Objects.requireNonNull(authentication.getPrincipal()));

        return ResponseEntity.ok(token);

    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody UserRequestDTO registerDTO) {
        userService.createUser(registerDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("User registered successfully");
    }
}
