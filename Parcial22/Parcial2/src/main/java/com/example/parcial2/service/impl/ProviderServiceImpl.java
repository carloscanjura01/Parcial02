package com.example.parcial2.service.impl;

import com.example.parcial2.dto.request.ProviderCreateRequest;
import com.example.parcial2.dto.request.ProviderUpdateRequest;
import com.example.parcial2.dto.response.ProviderResponse;
import com.example.parcial2.entity.MagicProvider;
import com.example.parcial2.exception.ConflictException;
import com.example.parcial2.exception.NotFoundException;
import com.example.parcial2.mapper.ProviderMapper;
import com.example.parcial2.repository.MagicArticleRepository;
import com.example.parcial2.repository.MagicProviderRepository;
import com.example.parcial2.service.ProviderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProviderServiceImpl implements ProviderService {

    private final MagicProviderRepository providerRepository;
    private final MagicArticleRepository articleRepository;
    private final ProviderMapper providerMapper;

    public ProviderServiceImpl(MagicProviderRepository providerRepository,
                               MagicArticleRepository articleRepository,
                               ProviderMapper providerMapper) {
        this.providerRepository = providerRepository;
        this.articleRepository = articleRepository;
        this.providerMapper = providerMapper;
    }

    @Override
    @Transactional
    public ProviderResponse create(ProviderCreateRequest request) {
        String name = request.name().trim();

        // Conflicto: nombre único de proveedor (case-insensitive)
        if (providerRepository.existsByNameIgnoreCase(name)) {
            throw new ConflictException("Ya existe un proveedor con el nombre '" + name + "'");
        }

        MagicProvider provider = providerMapper.toEntity(request);
        provider.setName(name);
        MagicProvider saved = providerRepository.save(provider);
        return providerMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ProviderResponse getById(Long id) {
        MagicProvider provider = findOrThrow(id);
        return providerMapper.toResponse(provider);
    }

    @Override
    @Transactional
    public ProviderResponse update(Long id, ProviderUpdateRequest request) {
        MagicProvider provider = findOrThrow(id);
        String newName = request.name().trim();

        // Conflicto: nombre duplicado con otro proveedor
        if (providerRepository.existsByNameIgnoreCaseAndIdNot(newName, id)) {
            throw new ConflictException("Ya existe otro proveedor con el nombre '" + newName + "'");
        }

        provider.setName(newName);
        provider.setType(request.type());
        provider.setActive(request.active());

        MagicProvider updated = providerRepository.save(provider);
        return providerMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        MagicProvider provider = findOrThrow(id);

        // Conflicto: no se puede eliminar un proveedor con artículos asociados
        if (articleRepository.existsByProviderId(id)) {
            throw new ConflictException(
                    "No se puede eliminar el proveedor '" + provider.getName() +
                            "' porque tiene artículos asociados. Reasigne o elimine sus artículos primero.");
        }

        providerRepository.delete(provider);
    }

    private MagicProvider findOrThrow(Long id) {
        return providerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Proveedor con id " + id + " no encontrado"));
    }
}
