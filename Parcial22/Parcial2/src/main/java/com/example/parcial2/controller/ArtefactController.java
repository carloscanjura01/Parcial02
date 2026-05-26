package com.example.parcial2.controller;

import com.example.parcial2.dto.request.ArtefactCreateRequest;
import com.example.parcial2.dto.request.ArtefactUpdateRequest;
import com.example.parcial2.dto.response.ArtefactResponse;
import com.example.parcial2.entity.enums.MagicType;
import com.example.parcial2.service.ArtefactService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/artefacts")
public class ArtefactController {

    private final ArtefactService artefactService;

    public ArtefactController(ArtefactService artefactService) {
        this.artefactService = artefactService;
    }

    // POST /artefacts -> 201 Created
    @PostMapping
    public ResponseEntity<ArtefactResponse> create(@Valid @RequestBody ArtefactCreateRequest request) {
        ArtefactResponse created = artefactService.create(request);
        return ResponseEntity
                .created(URI.create("/artefacts/" + created.id()))
                .body(created);
    }


    @GetMapping
    public ResponseEntity<List<ArtefactResponse>> search(
            @RequestParam(required = false) MagicType category,
            @RequestParam(name = "provider", required = false) Long providerId,
            @RequestParam(required = false) BigDecimal maxPrice) {
        return ResponseEntity.ok(artefactService.search(category, providerId, maxPrice));
    }

    // GET /artefacts/{id} -> 200 OK (incluye datos del proveedor)
    @GetMapping("/{id}")
    public ResponseEntity<ArtefactResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(artefactService.getById(id));
    }

    // PUT /artefacts/{id} -> 200 OK
    @PutMapping("/{id}")
    public ResponseEntity<ArtefactResponse> update(@PathVariable Long id,
                                                   @Valid @RequestBody ArtefactUpdateRequest request) {
        return ResponseEntity.ok(artefactService.update(id, request));
    }

    // DELETE /artefacts/{id} -> 204 No Content
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        artefactService.delete(id);
    }
}
