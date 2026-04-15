package org.example.microservicioautentificacion.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.microservicioautentificacion.dto.AuthRequest;
import org.example.microservicioautentificacion.dto.DecryptResponse;
import org.example.microservicioautentificacion.dto.TokenRequest;
import org.example.microservicioautentificacion.repositorio.AuthTokenRepository;
import org.example.microservicioautentificacion.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import static org.junit.jupiter.api.Assertions.*;

@WebMvcTest(AutenticacionController.class)
class AutenticacionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AuthService authService;

    @MockBean
    private AuthTokenRepository authTokenRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void insert() throws Exception {
        AuthRequest request = new AuthRequest("Adrian", "1234");

        when(authService.insert(any(AuthRequest.class)))
                .thenReturn("token-123");

        mockMvc.perform(put("/auth/insert")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string("token-123"));
    }

    @Test
    void getToken() throws Exception {
        AuthRequest request = new AuthRequest("Adrian", "1234");

        when(authService.getToken(any(AuthRequest.class)))
                .thenReturn("token-abc");

        mockMvc.perform(post("/auth/token")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string("token-abc"));
    }

    @Test
    void decrypt() throws Exception {
        TokenRequest request = new TokenRequest();
        request.setToken("token-abc");

        DecryptResponse response =
                new DecryptResponse("Adrian", "1234");

        when(authService.decrypt(anyString()))
                .thenReturn(response);

        mockMvc.perform(post("/auth/decrypt")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.user").value("Adrian"))
                .andExpect(jsonPath("$.password").value("1234"));
    }

}