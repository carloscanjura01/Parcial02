package com.example.parcial2.mapper;

import com.example.parcial2.dto.request.ProviderCreateRequest;
import com.example.parcial2.dto.response.ProviderResponse;
import com.example.parcial2.entity.MagicProvider;
import org.springframework.stereotype.Component;

@Component
public class ProviderMapper {

    public MagicProvider toEntity(ProviderCreateRequest request) {
        return MagicProvider.builder()
                .name(request.name().trim())
                .type(request.type())
                .active(true)
                .build();
    }

    public ProviderResponse toResponse(MagicProvider provider) {
        return new ProviderResponse(
                provider.getId(),
                provider.getName(),
                provider.getType(),
                provider.getActive()
        );
    }
}
