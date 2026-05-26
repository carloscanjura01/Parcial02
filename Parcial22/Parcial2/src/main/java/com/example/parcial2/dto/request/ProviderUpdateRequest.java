package com.example.parcial2.dto.request;

import com.example.parcial2.entity.enums.MagicType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProviderUpdateRequest(

        @NotBlank(message = "El nombre del proveedor es obligatorio")
        @Size(max = 120, message = "El nombre del proveedor no debe exceder 120 caracteres")
        String name,

        @NotNull(message = "El tipo del proveedor es obligatorio")
        MagicType type,

        @NotNull(message = "El estado activo del proveedor es obligatorio")
        Boolean active
) {}
