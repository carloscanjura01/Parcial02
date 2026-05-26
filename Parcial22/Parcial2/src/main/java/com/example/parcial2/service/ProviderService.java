package com.example.parcial2.service;

import com.example.parcial2.dto.request.ProviderCreateRequest;
import com.example.parcial2.dto.request.ProviderUpdateRequest;
import com.example.parcial2.dto.response.ProviderResponse;

public interface ProviderService {

    ProviderResponse create(ProviderCreateRequest request);

    ProviderResponse getById(Long id);

    ProviderResponse update(Long id, ProviderUpdateRequest request);

    void delete(Long id);
}
