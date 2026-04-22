package org.example.microservicioautentificacion.service;

import org.example.microservicioautentificacion.dto.AuthRequest;
import org.example.microservicioautentificacion.dto.DecryptResponse;
import org.example.microservicioautentificacion.model.AuthToken;
import org.example.microservicioautentificacion.repositorio.AuthTokenRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;

@Service
public class AuthServiceImpl implements AuthService{

    private final AuthTokenRepository repository;

    public AuthServiceImpl(AuthTokenRepository repository) {
        this.repository = repository;
    }

    @Override
    public String insert(AuthRequest request) {

        LocalDateTime now = LocalDateTime.now();//LocalDateTime nos da la fecha actual
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/HH");//guardamos el formato dia/mes/hora
        //concateno el (user + password + fecha)
        String rawToken = request.getUser() + request.getPassword() + now.format(formatter);
        //aqui se hace la codificacion en Base64
        String encodedToken = Base64.getEncoder().encodeToString(rawToken.getBytes());

        //aqui guardo los datos en mongo
        AuthToken authToken = new AuthToken();
        authToken.setUser(request.getUser());
        authToken.setPassword(request.getPassword());
        authToken.setToken(encodedToken);
        authToken.setFechaAltaToken(now);

        repository.save(authToken);

        return encodedToken;
    }


    @Override
    public String getToken(AuthRequest request) {
        return repository.findByUserAndPassword(request.getUser(),request.getPassword()).map(AuthToken::getToken)
                .orElseThrow(() -> new RuntimeException("Token no encontrado"));
    }


    @Override
    public DecryptResponse decrypt(String token) {


        System.out.println("TOKEN EN AUTH >>> [" + token + "]");

        if (token == null || token.isBlank()) {
            throw new RuntimeException("Token no recibido");
        }

        token = token.trim();

        AuthToken authToken = repository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Token inválido"));

        DecryptResponse response = new DecryptResponse();
        response.setUser(authToken.getUser());
        response.setPassword(authToken.getPassword());

        return response;

    }


}
