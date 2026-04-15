package org.example.microservicioautentificacion.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Getter
@Setter
//@Builder
//@NoArgsConstructor
//@AllArgsConstructor
//@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AuthRequest {
    private String user;
    private String password;

    public AuthRequest() {
    }
    public AuthRequest(String user, String password) {
        this.user = user;
        this.password = password;
    }
}

