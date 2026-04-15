package org.example.microservicioautentificacion.controller;

import org.example.microservicioautentificacion.dto.AuthRequest;
import org.example.microservicioautentificacion.dto.DecryptResponse;
import org.example.microservicioautentificacion.dto.TokenRequest;
import org.example.microservicioautentificacion.model.AuthToken;
import org.example.microservicioautentificacion.repositorio.AuthTokenRepository;
import org.example.microservicioautentificacion.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AutenticacionController {
        private final AuthService authService;
        private final AuthTokenRepository repository;

        public AutenticacionController(AuthService authService, AuthTokenRepository repository) {
            this.authService = authService;
            this.repository=repository;
        }

        @PutMapping("/insert")//Mantengo como put porque loindica el enunciado pero la regla indica que deberia ser post
        //devuelvo token
        public ResponseEntity<String> insert(@RequestBody AuthRequest request) {
            String token = authService.insert(request);
            return ResponseEntity.ok(token);
        }

        @PostMapping("/token")
        public ResponseEntity<String> getToken(@RequestBody AuthRequest request) {
            /*return repository.findByUserAndPassword(
                    request.getUser(),
                    request.getPassword())
                    .map(authToken -> ResponseEntity.ok(authToken.getToken()))//si existe
                    .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());*/ //si no existe
            return ResponseEntity.ok(authService.getToken(request));
        }

        @PostMapping("/decrypt")
        public ResponseEntity<DecryptResponse> decrypt(
                @RequestBody TokenRequest request) {
            return ResponseEntity.ok(authService.decrypt(request.getToken()));
        }

}
