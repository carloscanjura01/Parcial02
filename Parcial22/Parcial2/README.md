# The Magic Wand - Segundo Examen Parcial PNC

Sistema de manejo de artículos mágicos para The Magic Wand. Construido con Spring Boot 4 + JPA + PostgreSQL siguiendo arquitectura N-Capas.

## Stack

- Java 26
- Spring Boot 4.0.6 (web-mvc, data-jpa, validation)
- PostgreSQL
- Lombok

## Preparación

### 1. Crear la base de datos

```sql
CREATE DATABASE mgic_wand;
```

### 2. Configurar credenciales

En `src/main/resources/application.yaml` ajusta `username` y `password` según tu instalación de PostgreSQL si es distinto a `postgres / postgres`.

### 3. Ejecutar

```bash
./mvnw spring-boot:run
```

La app levanta en `http://localhost:8080`. El DDL se genera automáticamente con `ddl-auto: update`.

## Arquitectura (N-Capas)

```
controller   → ProviderController, ArtefactController          (capa de presentación / REST)
service      → ProviderService, ArtefactService (+ impls)      (capa de lógica de negocio)
repository   → MagicProviderRepository, MagicArticleRepository (capa de acceso a datos)
entity       → MagicProvider, MagicArticle, MagicType (enum)   (modelo de dominio)
dto          → request / response (records inmutables)         (contratos de la API)
mapper       → ProviderMapper, ArtefactMapper                  (entity ↔ DTO)
exception    → excepciones + GlobalExceptionHandler            (manejo de errores)
```

## Endpoints

### Providers

| Método | Path                | Descripción                                |
|--------|---------------------|--------------------------------------------|
| POST   | `/providers`        | Crear proveedor                            |
| GET    | `/providers/{id}`   | Obtener proveedor por ID                   |
| PUT    | `/providers/{id}`   | Actualizar (incluye `active`)              |
| DELETE | `/providers/{id}`   | Eliminar (solo si no tiene artículos)      |

### Artefacts

| Método | Path                                                | Descripción                                |
|--------|-----------------------------------------------------|--------------------------------------------|
| POST   | `/artefacts`                                        | Crear artículo                             |
| GET    | `/artefacts?category=&provider=&maxPrice=`          | Listar con filtros opcionales (cualquier combinación) |
| GET    | `/artefacts/{id}`                                   | Obtener artículo (incluye proveedor)       |
| PUT    | `/artefacts/{id}`                                   | Actualizar artículo                        |
| DELETE | `/artefacts/{id}`                                   | Eliminar artículo                          |

## Reglas de negocio aplicadas

- **Nombre único de artículo** (case-insensitive): `"ESPADA"` y `"espada"` son el mismo artículo → 409.
- **Precio > 0** estrictamente → 400 (validación) si no se cumple.
- **El proveedor debe existir** al crear/modificar artículo → 404 si no se encuentra.
- **El tipo del artículo debe coincidir con el tipo del proveedor** → 422.
- **Proveedor inactivo no puede abastecer artículos** → 422.
- **No se puede eliminar un proveedor con artículos** → 409.

## Códigos HTTP

| Código | Significado                       | Cuándo                                                     |
|--------|-----------------------------------|------------------------------------------------------------|
| 200    | OK                                | GET / PUT exitosos                                         |
| 201    | Created                           | POST exitoso                                               |
| 204    | No Content                        | DELETE exitoso                                             |
| 400    | Bad Request                       | Validaciones de Bean Validation, JSON inválido             |
| 404    | Not Found                         | Entidad no encontrada                                      |
| 409    | Conflict                          | Nombre duplicado, eliminación con artículos asociados      |
| 422    | Unprocessable Entity              | Reglas de negocio (tipos no coinciden, proveedor inactivo) |

## Pruebas

Ver `requests.http` para una colección lista de peticiones que se pueden lanzar desde IntelliJ.
