package com.authservice.service;

import com.authservice.dto.get.GetAuthResponseDto;
import com.authservice.dto.post.PostLoginDto;
import com.authservice.dto.post.PostRegisterDto;
import com.authservice.entity.User;
import com.authservice.enums.RoleEnum;
import com.authservice.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceTest {

    @InjectMocks
    private AuthService authService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtTokenProvider jwtTokenProvider;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void register_shouldSaveUserAndReturnToken() {
        PostRegisterDto dto = new PostRegisterDto();
        dto.setUsername("testuser");
        dto.setPassword("testpass");
        dto.setEmail("test@mail.com");
        dto.setRole(RoleEnum.CLIENT);

        when(userRepository.findByUsername("testuser")).thenReturn(Optional.empty());
        when(userRepository.findByEmail("test@mail.com")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("testpass")).thenReturn("encodedpass");
        when(jwtTokenProvider.generateToken(any(User.class))).thenReturn("testtoken");
        when(userRepository.save(any(User.class))).thenAnswer(invocation -> invocation.getArgument(0));

        GetAuthResponseDto response = authService.register(dto);

        assertEquals("testtoken", response.getToken());
        assertEquals("testuser", response.getUsername());
        assertEquals("test@mail.com", response.getEmail());
        assertEquals("CLIENT", response.getRole());
    }

    @Test
    void register_shouldThrowExceptionIfUsernameExists() {
        PostRegisterDto dto = new PostRegisterDto();
        dto.setUsername("testuser");
        dto.setPassword("testpass");
        dto.setEmail("test@mail.com");
        dto.setRole(RoleEnum.CLIENT);

        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(new User()));

        assertThrows(ResponseStatusException.class, () -> authService.register(dto));
    }

    @Test
    void login_shouldReturnTokenIfCredentialsCorrect() {
        PostLoginDto dto = new PostLoginDto();
        dto.setUsername("testuser");
        dto.setPassword("testpass");

        User user = new User("testuser", "encodedpass", "test@mail.com", RoleEnum.CLIENT);

        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("testpass", "encodedpass")).thenReturn(true);
        when(jwtTokenProvider.generateToken(any(User.class))).thenReturn("testtoken");

        GetAuthResponseDto response = authService.login(dto);

        assertEquals("testtoken", response.getToken());
        assertEquals("testuser", response.getUsername());
        assertEquals("test@mail.com", response.getEmail());
    }

    @Test
    void login_shouldThrowExceptionIfUserNotFound() {
        PostLoginDto dto = new PostLoginDto();
        dto.setUsername("notfound");
        dto.setPassword("testpass");

        when(userRepository.findByUsername("notfound")).thenReturn(Optional.empty());

        assertThrows(ResponseStatusException.class, () -> authService.login(dto));
    }

    @Test
    void login_shouldThrowExceptionIfWrongPassword() {
        PostLoginDto dto = new PostLoginDto();
        dto.setUsername("testuser");
        dto.setPassword("wrongpass");

        User user = new User("testuser", "encodedpass", "test@mail.com", RoleEnum.CLIENT);

        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrongpass", "encodedpass")).thenReturn(false);

        assertThrows(ResponseStatusException.class, () -> authService.login(dto));
    }
}