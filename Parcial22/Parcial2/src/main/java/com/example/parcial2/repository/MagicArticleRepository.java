package com.example.parcial2.repository;

import com.example.parcial2.entity.MagicArticle;
import com.example.parcial2.entity.enums.MagicType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface MagicArticleRepository extends JpaRepository<MagicArticle, Long> {

    boolean existsByNameIgnoreCase(String name);

    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);

    /**
     * Indica si un proveedor tiene al menos un artículo asociado.
     * Usado para bloquear la eliminación de proveedores con artículos.
     */
    boolean existsByProviderId(Long providerId);

    /**
     * Búsqueda con filtros opcionales:
     *   - category (tipo)
     *   - providerId
     *   - maxPrice
     * Cualquier combinación o ninguno.
     */
    @Query("""
            SELECT a FROM MagicArticle a
            WHERE (:category IS NULL OR a.type = :category)
              AND (:providerId IS NULL OR a.provider.id = :providerId)
              AND (:maxPrice IS NULL OR a.price <= :maxPrice)
            """)
    List<MagicArticle> search(@Param("category") MagicType category,
                              @Param("providerId") Long providerId,
                              @Param("maxPrice") BigDecimal maxPrice);
}
