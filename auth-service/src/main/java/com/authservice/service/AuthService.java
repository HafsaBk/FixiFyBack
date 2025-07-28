package com.authservice.service;

import com.authservice.dto.get.GetAuthResponseDto;
import com.authservice.dto.post.PostLoginDto;
import com.authservice.dto.post.PostRegisterDto;
import com.authservice.entity.User;
import com.authservice.enums.RoleEnum;
import com.authservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    public GetAuthResponseDto register(PostRegisterDto registerDto) {
        if (userRepository.findByUsername(registerDto.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Username already exists.");
        }
        if (userRepository.findByEmail(registerDto.getEmail()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email already exists.");
        }

        User user = new User(
                registerDto.getUsername(),
                passwordEncoder.encode(registerDto.getPassword()),
                registerDto.getEmail(),
                registerDto.getRole() == null ? RoleEnum.CLIENT : registerDto.getRole()
        );
        userRepository.save(user);

        String token = jwtTokenProvider.generateToken(user);

        return new GetAuthResponseDto(token, user.getUsername(), user.getEmail(), user.getRole().name());
    }

    public GetAuthResponseDto login(PostLoginDto loginDto) {
        User user = userRepository.findByUsername(loginDto.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found."));

        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid password.");
        }

        String token = jwtTokenProvider.generateToken(user);

        return new GetAuthResponseDto(token, user.getUsername(), user.getEmail(), user.getRole().name());
    }
}