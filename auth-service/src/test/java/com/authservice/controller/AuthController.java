package com.authservice.controller;

import com.authservice.dto.post.PostLoginDto;
import com.authservice.dto.post.PostRegisterDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.authservice.service.AuthService;
import com.authservice.dto.get.GetAuthResponseDto;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuthController.class)
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthService authService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void register_shouldReturnToken() throws Exception {
        PostRegisterDto dto = new PostRegisterDto();
        dto.setUsername("testuser");
        dto.setPassword("testpass");
        dto.setEmail("test@mail.com");

        GetAuthResponseDto responseDto = new GetAuthResponseDto("token", "testuser", "test@mail.com", "CLIENT");
        when(authService.register(any(PostRegisterDto.class))).thenReturn(responseDto);

        mockMvc.perform(post("/api/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("token"))
                .andExpect(jsonPath("$.username").value("testuser"));
    }

    @Test
    void login_shouldReturnToken() throws Exception {
        PostLoginDto dto = new PostLoginDto();
        dto.setUsername("testuser");
        dto.setPassword("testpass");

        GetAuthResponseDto responseDto = new GetAuthResponseDto("token", "testuser", "test@mail.com", "CLIENT");
        when(authService.login(any(PostLoginDto.class))).thenReturn(responseDto);

        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("token"))
                .andExpect(jsonPath("$.username").value("testuser"));
    }
}