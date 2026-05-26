package com.example.parcial2.service;

import com.example.parcial2.dto.request.ArtefactCreateRequest;
import com.example.parcial2.dto.request.ArtefactUpdateRequest;
import com.example.parcial2.dto.response.ArtefactResponse;
import com.example.parcial2.entity.enums.MagicType;

import java.math.BigDecimal;
import java.util.List;

public interface ArtefactService {

    ArtefactResponse create(ArtefactCreateRequest request);

    ArtefactResponse getById(Long id);

    List<ArtefactResponse> search(MagicType category, Long providerId, BigDecimal maxPrice);

    ArtefactResponse update(Long id, ArtefactUpdateRequest request);

    void delete(Long id);
}
