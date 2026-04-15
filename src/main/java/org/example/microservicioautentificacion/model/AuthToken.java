package org.example.microservicioautentificacion.model;


import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
@Getter
@Setter
@Document(collection = "auth_tokens")
public class AuthToken {

    @Id
    private String id;
    private String user;
    private String password;
    private String token;
    private LocalDateTime fechaAltaToken;

}
