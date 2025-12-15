package com.tallerfinal.iudigital.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Set;

@Data
public class UsuarioDTO {

    @NotBlank(message = "El username es obligatorio")
    private String username;

    @NotBlank(message = "El password es obligatorio")
    private String password;

    private Set<String> roles; // ["ROLE_ADMIN", "ROLE_USER"]
}