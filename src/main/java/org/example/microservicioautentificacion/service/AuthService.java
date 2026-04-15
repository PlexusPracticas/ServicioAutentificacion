package org.example.microservicioautentificacion.service;

import org.example.microservicioautentificacion.dto.AuthRequest;
import org.example.microservicioautentificacion.dto.DecryptResponse;

public interface AuthService {
    String insert(AuthRequest request);
    String getToken(AuthRequest request);
    DecryptResponse decrypt(String token);
}
