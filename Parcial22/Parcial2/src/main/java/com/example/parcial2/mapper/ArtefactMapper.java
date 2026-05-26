package com.example.parcial2.mapper;

import com.example.parcial2.dto.request.ArtefactCreateRequest;
import com.example.parcial2.dto.response.ArtefactResponse;
import com.example.parcial2.entity.MagicArticle;
import com.example.parcial2.entity.MagicProvider;
import org.springframework.stereotype.Component;

@Component
public class ArtefactMapper {

    private final ProviderMapper providerMapper;

    public ArtefactMapper(ProviderMapper providerMapper) {
        this.providerMapper = providerMapper;
    }

    public MagicArticle toEntity(ArtefactCreateRequest request, MagicProvider provider) {
        return MagicArticle.builder()
                .name(request.name().trim())
                .type(request.type())
                .price(request.price())
                .provider(provider)
                .build();
    }

    public ArtefactResponse toResponse(MagicArticle article) {
        return new ArtefactResponse(
                article.getId(),
                article.getName(),
                article.getType(),
                article.getPrice(),
                providerMapper.toResponse(article.getProvider())
        );
    }
}
