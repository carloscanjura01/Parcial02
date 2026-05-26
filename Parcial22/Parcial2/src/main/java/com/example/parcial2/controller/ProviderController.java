package com.example.parcial2.controller;

import com.example.parcial2.dto.request.ProviderCreateRequest;
import com.example.parcial2.dto.request.ProviderUpdateRequest;
import com.example.parcial2.dto.response.ProviderResponse;
import com.example.parcial2.service.ProviderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/providers")
public class ProviderController {

    private final ProviderService providerService;

    public ProviderController(ProviderService providerService) {
        this.providerService = providerService;
    }

    // POST /providers -> 201 Created
    @PostMapping
    public ResponseEntity<ProviderResponse> create(@Valid @RequestBody ProviderCreateRequest request) {
        ProviderResponse created = providerService.create(request);
        return ResponseEntity
                .created(URI.create("/providers/" + created.id()))
                .body(created);
    }

    // GET /providers/{id} -> 200 OK
    @GetMapping("/{id}")
    public ResponseEntity<ProviderResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(providerService.getById(id));
    }

    // PUT /providers/{id} -> 200 OK
    @PutMapping("/{id}")
    public ResponseEntity<ProviderResponse> update(@PathVariable Long id,
                                                   @Valid @RequestBody ProviderUpdateRequest request) {
        return ResponseEntity.ok(providerService.update(id, request));
    }

    // DELETE /providers/{id} -> 204 No Content
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<?> delete(@PathVariable Long id) {
        providerService.delete(id);
    return ResponseEntity.ok(null);
    }}
