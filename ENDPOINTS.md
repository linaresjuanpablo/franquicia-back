# Franquicia API - Endpoints para Postman

**Base URL:** `http://localhost:8090`
**Content-Type:** `application/json`

---

## FRANQUICIA

### 1. Crear Franquicia
- **Método:** `POST`
- **URL:** `http://localhost:8090/api/v1/franquicia/`
- **Body (raw JSON):**
```json
{
  "nombre": "Franquicia Norte"
}
```
- **Respuesta exitosa (201):**
```json
{
  "message": "Franquicia creada exitosamente",
  "data": {
    "id": 1,
    "nombre": "Franquicia Norte"
  }
}
```

---

### 2. Actualizar Nombre de Franquicia
- **Método:** `PATCH`
- **URL:** `http://localhost:8090/api/v1/franquicia/{id}/nombre`
- **Ejemplo:** `http://localhost:8090/api/v1/franquicia/1/nombre`
- **Body (raw JSON):**
```json
{
  "nombre": "Franquicia Norte Actualizada"
}
```
- **Respuesta exitosa (200):**
```json
{
  "message": "Nombre de franquicia actualizado exitosamente",
  "data": null
}
```

---

### 3. Obtener Top Producto por Sucursal (mayor stock)
- **Método:** `GET`
- **URL:** `http://localhost:8090/api/v1/franquicia/{id}/top-productos`
- **Ejemplo:** `http://localhost:8090/api/v1/franquicia/1/top-productos`
- **Sin Body**
- **Respuesta exitosa (200):**
```json
{
  "message": "Top productos por sucursal obtenidos exitosamente",
  "data": [
    {
      "sucursalId": 1,
      "sucursalNombre": "Sucursal Centro",
      "productoId": 3,
      "productoNombre": "Producto A",
      "stock": 100
    }
  ]
}
```

---

## SUCURSAL

### 4. Crear Sucursal (asociada a una franquicia)
- **Método:** `POST`
- **URL:** `http://localhost:8090/api/v1/sucursal/franquicia/{franquiciaId}`
- **Ejemplo:** `http://localhost:8090/api/v1/sucursal/franquicia/1`
- **Body (raw JSON):**
```json
{
  "nombre": "Sucursal Centro"
}
```
- **Respuesta exitosa (201):**
```json
{
  "message": "Sucursal creada exitosamente",
  "data": {
    "id": 1,
    "nombre": "Sucursal Centro"
  }
}
```

---

### 5. Actualizar Nombre de Sucursal
- **Método:** `PATCH`
- **URL:** `http://localhost:8090/api/v1/sucursal/{id}/nombre`
- **Ejemplo:** `http://localhost:8090/api/v1/sucursal/1/nombre`
- **Body (raw JSON):**
```json
{
  "nombre": "Sucursal Centro Actualizada"
}
```
- **Respuesta exitosa (200):**
```json
{
  "message": "Nombre de sucursal actualizado exitosamente",
  "data": null
}
```

---

## PRODUCTO

### 6. Crear Producto (asociado a una sucursal)
- **Método:** `POST`
- **URL:** `http://localhost:8090/api/v1/producto/sucursal/{sucursalId}`
- **Ejemplo:** `http://localhost:8090/api/v1/producto/sucursal/1`
- **Body (raw JSON):**
```json
{
  "nombre": "Producto A",
  "stock": 50
}
```
- **Respuesta exitosa (201):**
```json
{
  "message": "Producto creado exitosamente",
  "data": {
    "id": 1,
    "nombre": "Producto A",
    "stock": 50
  }
}
```

---

### 7. Eliminar Producto de una Sucursal
- **Método:** `DELETE`
- **URL:** `http://localhost:8090/api/v1/producto/sucursal/{sucursalId}/{productoId}`
- **Ejemplo:** `http://localhost:8090/api/v1/producto/sucursal/1/1`
- **Sin Body**
- **Respuesta exitosa (204):** Sin contenido

---

### 8. Actualizar Stock de un Producto
- **Método:** `PATCH`
- **URL:** `http://localhost:8090/api/v1/producto/{id}/stock`
- **Ejemplo:** `http://localhost:8090/api/v1/producto/1/stock`
- **Body (raw JSON):**
```json
{
  "stock": 200
}
```
- **Respuesta exitosa (200):**
```json
{
  "message": "Stock del producto actualizado exitosamente",
  "data": null
}
```

---

### 9. Actualizar Nombre de un Producto
- **Método:** `PATCH`
- **URL:** `http://localhost:8090/api/v1/producto/{id}/nombre`
- **Ejemplo:** `http://localhost:8090/api/v1/producto/1/nombre`
- **Body (raw JSON):**
```json
{
  "nombre": "Producto A Renombrado"
}
```
- **Respuesta exitosa (200):**
```json
{
  "message": "Nombre del producto actualizado exitosamente",
  "data": null
}
```

---

## FLUJO DE PRUEBA SUGERIDO

Seguir este orden para probar correctamente ya que hay dependencias entre entidades:

```
1. POST  /api/v1/franquicia/                          → Crear franquicia (guarda el id retornado)
2. POST  /api/v1/sucursal/franquicia/{franquiciaId}   → Crear sucursal usando el id anterior
3. POST  /api/v1/producto/sucursal/{sucursalId}       → Crear producto usando el id de sucursal
4. PATCH /api/v1/producto/{id}/stock                  → Actualizar stock del producto
5. GET   /api/v1/franquicia/{id}/top-productos        → Ver top producto por sucursal
6. PATCH /api/v1/franquicia/{id}/nombre               → Renombrar franquicia
7. PATCH /api/v1/sucursal/{id}/nombre                 → Renombrar sucursal
8. PATCH /api/v1/producto/{id}/nombre                 → Renombrar producto
9. DELETE /api/v1/producto/sucursal/{sucursalId}/{productoId} → Eliminar producto
```

---

## DOCUMENTACION SWAGGER

También puede explorar y probar los endpoints directamente desde:
`http://localhost:8090/swagger-ui.html`
