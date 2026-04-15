# Franquicia Microservice

Microservicio de gestión de franquicias desarrollado con Spring Boot 3.3.4, arquitectura hexagonal y programación reactiva con Spring WebFlux + R2DBC.

## Tecnologías

- Java 17
- Spring Boot 3.3.4
- Spring WebFlux (programación reactiva)
- Spring Data R2DBC
- R2DBC MySQL (`io.asyncer:r2dbc-mysql:1.1.3`)
- MySQL 8.0
- MapStruct 1.5.5.Final
- Lombok
- SpringDoc OpenAPI 2.3.0 (WebFlux)
- Gradle 8.4

## Arquitectura

El proyecto sigue la arquitectura hexagonal (Ports & Adapters) con programación reactiva en todas sus capas:

```
com.franquicia.accenture
├── domain
│   ├── api          → Puertos de entrada (interfaces de servicio — retornan Mono/Flux)
│   ├── exception    → Excepciones de dominio
│   ├── model        → Modelos de dominio
│   ├── spi          → Puertos de salida (interfaces de persistencia — retornan Mono/Flux)
│   └── usecase      → Casos de uso (implementaciones reactivas)
├── application
│   ├── dto
│   │   ├── request  → DTOs de entrada
│   │   └── response → DTOs de salida
│   ├── handler      → Interfaces y implementaciones de handlers (reactivos)
│   └── mapper       → Mappers MapStruct (application layer)
└── infrastructure
    ├── configuration    → Configuración de beans
    ├── documentation    → Configuración OpenAPI/Swagger
    ├── exceptionhandler → Manejador global de excepciones (WebFlux)
    ├── input.rest       → Controladores REST reactivos (retornan Mono/Flux)
    └── out.jpa
        ├── adapter      → Adaptadores R2DBC reactivos
        ├── entity       → Entidades R2DBC
        ├── mapper       → Mappers de entidades
        └── repository   → Repositorios reactivos (ReactiveCrudRepository)
```

### Flujo reactivo

Cada operación fluye de forma no bloqueante de extremo a extremo:

```
Controller (Mono/Flux)
  → Handler (Mono/Flux)
    → UseCase (Mono/Flux con switchIfEmpty + flatMap)
      → Adapter (Mono/Flux)
        → ReactiveCrudRepository → MySQL (R2DBC)
```

## Endpoints

### Franquicia

| Método | URL | Descripción | Respuesta exitosa |
|--------|-----|-------------|-------------------|
| POST | `/api/v1/franquicia/` | Agregar nueva franquicia | 201 Created |
| PATCH | `/api/v1/franquicia/{id}/nombre` | Actualizar nombre de franquicia | 200 OK |
| GET | `/api/v1/franquicia/{id}/top-productos` | Obtener producto con mayor stock por sucursal | 200 OK |

### Sucursal

| Método | URL | Descripción | Respuesta exitosa |
|--------|-----|-------------|-------------------|
| POST | `/api/v1/sucursal/franquicia/{franquiciaId}` | Agregar sucursal a franquicia | 201 Created |
| PATCH | `/api/v1/sucursal/{id}/nombre` | Actualizar nombre de sucursal | 200 OK |

### Producto

| Método | URL | Descripción | Respuesta exitosa |
|--------|-----|-------------|-------------------|
| POST | `/api/v1/producto/sucursal/{sucursalId}` | Agregar producto a sucursal | 201 Created |
| DELETE | `/api/v1/producto/sucursal/{sucursalId}/{productoId}` | Eliminar producto de sucursal | 200 OK |
| PATCH | `/api/v1/producto/{id}/stock` | Actualizar stock de producto | 200 OK |
| PATCH | `/api/v1/producto/{id}/nombre` | Actualizar nombre de producto | 200 OK |

## Requisitos previos

- Java 17 o superior
- MySQL 8.0 con la base de datos `franquicia_db` y las tablas creadas
- Docker y Docker Compose (para despliegue con Docker)

## Base de datos

R2DBC no gestiona el esquema automáticamente. Las tablas deben existir antes de arrancar la aplicación.

### Crear base de datos y tablas

```sql
CREATE DATABASE IF NOT EXISTS franquicia_db;
USE franquicia_db;

CREATE TABLE IF NOT EXISTS franquicias (
    id     BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS sucursales (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre        VARCHAR(255) NOT NULL,
    franquicia_id BIGINT NOT NULL
);

CREATE TABLE IF NOT EXISTS productos (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(255) NOT NULL,
    stock       INT NOT NULL,
    sucursal_id BIGINT NOT NULL
);
```

## Despliegue local (sin Docker)

### 1. Configurar credenciales

Edita `src/main/resources/application.yml`:

```yaml
spring:
  r2dbc:
    url: r2dbc:mysql://localhost:3306/franquicia_db?createDatabaseIfNotExist=true
    username: root
    password: tu_password
```

### 2. Compilar y ejecutar

```bash
# En Windows
./gradlew.bat bootRun

# En Linux/Mac
./gradlew bootRun
```

O compilar el JAR y ejecutarlo:

```bash
./gradlew bootJar
java -jar build/libs/franquicia-0.0.1-SNAPSHOT.jar
```

## Despliegue con Docker Compose

### 1. Construir e iniciar todos los servicios

```bash
docker-compose up --build
```

Esto iniciará:
- MySQL en el puerto 3306
- La aplicación Spring Boot en el puerto 8090

### 2. Solo iniciar (si ya está compilado)

```bash
docker-compose up
```

### 3. Detener los servicios

```bash
docker-compose down
```

### 4. Detener y eliminar volúmenes (borra datos de BD)

```bash
docker-compose down -v
```

## Documentación API (Swagger UI)

Una vez iniciada la aplicación, accede a:

- Swagger UI: http://localhost:8090/swagger-ui.html
- OpenAPI JSON: http://localhost:8090/v3/api-docs

## Ejemplos de uso

### Crear una franquicia

```bash
curl -X POST http://localhost:8090/api/v1/franquicia/ \
  -H "Content-Type: application/json" \
  -d '{"nombre": "McDonald'\''s"}'
```

### Agregar una sucursal

```bash
curl -X POST http://localhost:8090/api/v1/sucursal/franquicia/1 \
  -H "Content-Type: application/json" \
  -d '{"nombre": "Sucursal Norte"}'
```

### Agregar un producto

```bash
curl -X POST http://localhost:8090/api/v1/producto/sucursal/1 \
  -H "Content-Type: application/json" \
  -d '{"nombre": "Big Mac", "stock": 100}'
```

### Eliminar un producto de una sucursal

```bash
curl -X DELETE http://localhost:8090/api/v1/producto/sucursal/1/1
```

Respuesta:

```json
{
  "message": "El producto fue eliminado con exito",
  "data": null
}
```

### Actualizar stock de un producto

```bash
curl -X PATCH http://localhost:8090/api/v1/producto/1/stock \
  -H "Content-Type: application/json" \
  -d '{"stock": 150}'
```

### Obtener top productos por sucursal

```bash
curl -X GET http://localhost:8090/api/v1/franquicia/1/top-productos
```

## Estructura de respuestas

Todas las respuestas usan el wrapper `ApiResponse<T>`:

```json
{
  "message": "Descripción del resultado",
  "data": { ... }
}
```

Cuando no hay datos que retornar (operaciones de escritura/eliminación), `data` es `null`:

```json
{
  "message": "El producto fue eliminado con exito",
  "data": null
}
```

### Errores de validación (400)

```json
{
  "timestamp": "2024-01-01T12:00:00",
  "status": 400,
  "error": "Error de validación",
  "errors": {
    "nombre": "El nombre no puede estar vacío"
  }
}
```

### Recurso no encontrado (404)

```json
{
  "timestamp": "2024-01-01T12:00:00",
  "status": 404,
  "error": "Recurso no encontrado",
  "message": "Producto no encontrado con id: 1"
}
```

## Tests

```bash
./gradlew test
```

Los tests usan H2 en memoria con R2DBC (`r2dbc-h2`). El esquema de tablas se inicializa automáticamente desde `src/test/resources/schema.sql`.

## Diferencias clave con Spring MVC (bloqueante)

| Aspecto | Spring MVC (anterior) | Spring WebFlux (actual) |
|---------|----------------------|------------------------|
| Modelo de programación | Bloqueante (imperativo) | Reactivo (Mono/Flux) |
| Driver de BD | JDBC + JPA/Hibernate | R2DBC (no bloqueante) |
| Repositorios | `JpaRepository` | `ReactiveCrudRepository` |
| Relaciones en entidades | `@OneToMany`, `@ManyToOne` | FK como `Long` (manual) |
| Manejo de errores | `orElseThrow()` | `switchIfEmpty(Mono.error(...))` |
| Validación en controladores | `MethodArgumentNotValidException` | `WebExchangeBindException` |
| DDL automático | `hibernate.ddl-auto` | Manual (schema.sql) |
