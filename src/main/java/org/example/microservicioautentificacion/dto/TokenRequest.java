package org.example.microservicioautentificacion.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TokenRequest {
    private String token;

    public TokenRequest() {
    }
    public TokenRequest(String token) {
        this.token = token;
    }
}
