package com.example.parcial2.entity;

import com.example.parcial2.entity.enums.MagicType;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "magic_providers",
        uniqueConstraints = @UniqueConstraint(name = "uk_provider_name", columnNames = "name")
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MagicProvider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MagicType type;

    /**
     * Bandera de actividad del proveedor.
     * El enunciado menciona "incluye cambio de activo" en el PUT
     * y "proveedor inactivo" como ejemplo de error 422.
     */
    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;

    @OneToMany(mappedBy = "provider", fetch = FetchType.LAZY)
    @Builder.Default
    private List<MagicArticle> articles = new ArrayList<>();
}
