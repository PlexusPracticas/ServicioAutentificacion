package org.example.microservicioautentificacion.repositorio;

import org.example.microservicioautentificacion.model.AuthToken;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthTokenRepository extends MongoRepository<AuthToken,String> {

    Optional<AuthToken> findByUserAndPassword(String user, String password);
    Optional<AuthToken> findByToken(String token);

}
