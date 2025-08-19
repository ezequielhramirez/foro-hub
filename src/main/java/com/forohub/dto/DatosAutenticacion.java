package com.forohub.dto;

import jakarta.validation.constraints.NotBlank;

public record DatosAutenticacion(
    @NotBlank(message = "El nombre de usuario es obligatorio")
    String username,
    
    @NotBlank(message = "La contraseña es obligatoria")
    String password
) {}
