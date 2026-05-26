package com.example.parcial2.repository;

import com.example.parcial2.entity.MagicProvider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MagicProviderRepository extends JpaRepository<MagicProvider, Long> {

    boolean existsByNameIgnoreCase(String name);

    /**
     * Verifica si existe otro proveedor con el mismo nombre pero distinto id.
     * Útil al actualizar para no chocar consigo mismo.
     */
    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);
}
