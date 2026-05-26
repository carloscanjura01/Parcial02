package com.example.parcial2.service.impl;

import com.example.parcial2.dto.request.ArtefactCreateRequest;
import com.example.parcial2.dto.request.ArtefactUpdateRequest;
import com.example.parcial2.dto.response.ArtefactResponse;
import com.example.parcial2.entity.MagicArticle;
import com.example.parcial2.entity.MagicProvider;
import com.example.parcial2.entity.enums.MagicType;
import com.example.parcial2.exception.BusinessRuleException;
import com.example.parcial2.exception.ConflictException;
import com.example.parcial2.exception.NotFoundException;
import com.example.parcial2.mapper.ArtefactMapper;
import com.example.parcial2.repository.MagicArticleRepository;
import com.example.parcial2.repository.MagicProviderRepository;
import com.example.parcial2.service.ArtefactService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ArtefactServiceImpl implements ArtefactService {

    private final MagicArticleRepository articleRepository;
    private final MagicProviderRepository providerRepository;
    private final ArtefactMapper artefactMapper;

    public ArtefactServiceImpl(MagicArticleRepository articleRepository,
                               MagicProviderRepository providerRepository,
                               ArtefactMapper artefactMapper) {
        this.articleRepository = articleRepository;
        this.providerRepository = providerRepository;
        this.artefactMapper = artefactMapper;
    }

    @Override
    @Transactional
    public ArtefactResponse create(ArtefactCreateRequest request) {
        String name = request.name().trim();

        // 409 - Nombre único de artículo (ignorando mayúsculas/minúsculas)
        if (articleRepository.existsByNameIgnoreCase(name)) {
            throw new ConflictException("Ya existe un artículo con el nombre '" + name + "'");
        }

        // 404 - El proveedor debe existir
        MagicProvider provider = providerRepository.findById(request.providerId())
                .orElseThrow(() -> new NotFoundException(
                        "Proveedor con id " + request.providerId() + " no encontrado"));

        // 422 - reglas de negocio del proveedor / tipo
        validateProviderBusinessRules(provider, request.type());

        MagicArticle article = artefactMapper.toEntity(request, provider);
        article.setName(name);
        MagicArticle saved = articleRepository.save(article);
        return artefactMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ArtefactResponse getById(Long id) {
        MagicArticle article = findOrThrow(id);
        return artefactMapper.toResponse(article);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ArtefactResponse> search(MagicType category, Long providerId, BigDecimal maxPrice) {
        return articleRepository.search(category, providerId, maxPrice)
                .stream()
                .map(artefactMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public ArtefactResponse update(Long id, ArtefactUpdateRequest request) {
        MagicArticle article = findOrThrow(id);
        String newName = request.name().trim();

        // 409 - nombre duplicado contra otro artículo
        if (articleRepository.existsByNameIgnoreCaseAndIdNot(newName, id)) {
            throw new ConflictException("Ya existe otro artículo con el nombre '" + newName + "'");
        }

        // 404 - el proveedor debe existir
        MagicProvider provider = providerRepository.findById(request.providerId())
                .orElseThrow(() -> new NotFoundException(
                        "Proveedor con id " + request.providerId() + " no encontrado"));

        // 422 - reglas de negocio del proveedor / tipo
        validateProviderBusinessRules(provider, request.type());

        article.setName(newName);
        article.setType(request.type());
        article.setPrice(request.price());
        article.setProvider(provider);

        MagicArticle updated = articleRepository.save(article);
        return artefactMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        MagicArticle article = findOrThrow(id);
        articleRepository.delete(article);
    }

    // ------------------------------------------------------------------ //
    // Helpers
    // ------------------------------------------------------------------ //

    private MagicArticle findOrThrow(Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Artículo con id " + id + " no encontrado"));
    }

    /**
     * Reglas 422:
     *   - Proveedor inactivo no puede ser asignado.
     *   - Tipo del proveedor debe coincidir con la categoría del artículo.
     */
    private void validateProviderBusinessRules(MagicProvider provider, MagicType articleType) {
        if (Boolean.FALSE.equals(provider.getActive())) {
            throw new BusinessRuleException(
                    "El proveedor '" + provider.getName() + "' está inactivo y no puede abastecer artículos");
        }
        if (provider.getType() != articleType) {
            throw new BusinessRuleException(
                    "El tipo del artículo (" + articleType + ") no coincide con el tipo del proveedor (" +
                            provider.getType() + ")");
        }
    }
}
