package com.example.parcial2.dto.response;

import com.example.parcial2.entity.enums.MagicType;

public record ProviderResponse(
        Long id,
        String name,
        MagicType type,
        Boolean active
) {}
