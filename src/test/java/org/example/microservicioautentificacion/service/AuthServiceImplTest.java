package org.example.microservicioautentificacion.service;

import org.example.microservicioautentificacion.dto.AuthRequest;
import org.example.microservicioautentificacion.dto.DecryptResponse;
import org.example.microservicioautentificacion.model.AuthToken;
import org.example.microservicioautentificacion.repositorio.AuthTokenRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDateTime;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private AuthTokenRepository repository;

    @InjectMocks
    private AuthServiceImpl authService;

    @Test
    void insert() {

        AuthRequest request = new AuthRequest();
        request.setUser("Adrian");
        request.setPassword("1234");

        when(repository.save(any(AuthToken.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        String token = authService.insert(request);

        assertNotNull(token);
        assertFalse(token.isEmpty());

    }

    @Test
    void getTokenOk() {

        AuthRequest request = new AuthRequest();
        request.setUser("Adrian");
        request.setPassword("1234");

        AuthToken authToken = new AuthToken();
        authToken.setToken("token-abc");

        when(repository.findByUserAndPassword("Adrian", "1234"))
                .thenReturn(Optional.of(authToken));

        String token = authService.getToken(request);

        assertEquals("token-abc", token);

    }

    @Test
    void getTokenError() {

        AuthRequest request = new AuthRequest();
        request.setUser("Adrian");
        request.setPassword("1234");

        when(repository.findByUserAndPassword(anyString(), anyString()))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> authService.getToken(request)
        );

        assertEquals("Token no encontrado", exception.getMessage());
    }

    @Test
    void decryptOk() {

        AuthToken authToken = new AuthToken();
        authToken.setUser("Adrian");
        authToken.setPassword("1234");
        authToken.setFechaAltaToken(LocalDateTime.now());

        when(repository.findByToken("token-abc"))
                .thenReturn(Optional.of(authToken));

        DecryptResponse response = authService.decrypt("token-abc");

        assertEquals("Adrian", response.getUser());
        assertEquals("1234", response.getPassword());
    }

    @Test
    void decryptError() {

        when(repository.findByToken(anyString()))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> authService.decrypt("token-invalido")
        );

        assertEquals("Token inválido", exception.getMessage());
    }

}