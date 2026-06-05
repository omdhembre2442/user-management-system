package com.example.usermgmt.service;

import com.example.usermgmt.dto.LoginRequest;
import com.example.usermgmt.dto.LoginResponse;
import com.example.usermgmt.dto.RegisterRequest;
import com.example.usermgmt.entities.Role;
import com.example.usermgmt.entities.User;
import com.example.usermgmt.repository.RoleRepository;
import com.example.usermgmt.repository.UserRepository;
import com.example.usermgmt.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    public String register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Role role = roleRepository
                .findByName("ROLE_USER")
                .orElseThrow();

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                ));

        user.setRoles(Set.of(role));

        userRepository.save(user);

        return "User Registered Successfully";
    }

    public LoginResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow();

        String token =
                jwtService.generateToken(
                        new com.example.usermgmt.security
                                .CustomUserDetails(user)
                );

        return new LoginResponse(token);
    }
}
