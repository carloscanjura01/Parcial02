package com.example.parcial2.dto.response;

import com.example.parcial2.entity.enums.MagicType;

import java.math.BigDecimal;


public record ArtefactResponse(
        Long id,
        String name,
        MagicType type,
        BigDecimal price,
        ProviderResponse provider
) {}
