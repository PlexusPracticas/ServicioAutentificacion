package org.example.microservicioautentificacion.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DecryptResponse {
    private String user;
    private String password;

    public DecryptResponse() {
    }

    public DecryptResponse(String user,String password) {
        this.user = user;
        this.password = password;
    }


}
