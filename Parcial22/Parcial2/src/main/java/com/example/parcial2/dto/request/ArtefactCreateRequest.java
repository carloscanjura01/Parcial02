package com.example.parcial2.dto.request;

import com.example.parcial2.entity.enums.MagicType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ArtefactCreateRequest(

        @NotBlank(message = "El nombre del artículo es obligatorio")
        @Size(max = 150, message = "El nombre del artículo no debe exceder 150 caracteres")
        String name,

        @NotNull(message = "El tipo del artículo es obligatorio")
        MagicType type,

        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.01", message = "El precio debe ser mayor a cero")
        @Digits(integer = 17, fraction = 2, message = "Formato de precio inválido")
        BigDecimal price,

        @NotNull(message = "El proveedorId es obligatorio")
        Long providerId
) {}
