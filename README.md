# Productos API

API REST para la **gestión de productos** (Spring Boot 3, JPA/H2, Validación, Swagger/OpenAPI).
Proyecto integrador de Programación III – UTN.

## ⚙ Tecnologías

* Java 17
* Spring Boot 3 (Web, Validation, Data JPA)
* H2 Database (memoria)
* Lombok
* springdoc-openapi (Swagger UI)

## 🚀 Cómo ejecutar

### Requisitos

* Java 17 instalado
* Maven o el **Spring Boot Maven Plugin** (incluido)

### Ejecutar

```bash
# desde la raíz del proyecto
./mvnw spring-boot:run
# o con Maven instalado
mvn spring-boot:run
```

La app arranca en: `http://localhost:8080/`

### URLs útiles

* **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
* **OpenAPI JSON:** `http://localhost:8080/v3/api-docs`
* **H2 Console:** `http://localhost:8080/h2-console`

> H2 Console – credenciales:
>
> * JDBC URL: `jdbc:h2:mem:productosdb;DB_CLOSE_DELAY=-1`
> * User: `sa`
> * Pass: *(vacía)*

## 🔧 Configuración (application.properties)

```properties
spring.datasource.url=jdbc:h2:mem:productosdb;DB_CLOSE_DELAY=-1
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# Rutas de swagger
springdoc.swagger-ui.path=/swagger-ui
springdoc.api-docs.path=/v3/api-docs
```

## 📦 Endpoints

| Método | Ruta                             | Descripción              | Body (req)           | Respuesta      |
| -----: | -------------------------------- | ------------------------ | -------------------- | -------------- |
|    GET | `/api/productos`                 | Listar todos             | —                    | 200 JSON       |
|    GET | `/api/productos/{id}`            | Obtener por ID           | —                    | 200 / 404 JSON |
|    GET | `/api/productos/categoria/{cat}` | Filtrar por categoría    | —                    | 200 JSON       |
|   POST | `/api/productos`                 | Crear producto           | `ProductoDTO`        | 201 JSON       |
|    PUT | `/api/productos/{id}`            | Actualizar completo      | `ProductoDTO`        | 200 / 404 JSON |
|  PATCH | `/api/productos/{id}/stock`      | Actualizar solo el stock | `ActualizarStockDTO` | 200 / 404 JSON |
| DELETE | `/api/productos/{id}`            | Eliminar por ID          | —                    | 204 / 404 JSON |


## 📸 Capturas de prueba de la API

### 🧩 1. POST /api/productos — Creación exitosa
![POST crear producto 1](capturas/1.0_post_crear.png)
![POST crear producto 2](capturas/1.1_post_crear.png)

### ⚠️ 2. POST /api/productos — Error de validación (precio negativo/sin nombre/sin categoria)
![POST error 400](capturas/1.2_post_404.png)

### 📋 3. GET /api/productos — Listado general
![GET productos 1](capturas/2.0_get_todos.png)
![GET productos 2](capturas/2.1_get_todos.png)

### 🔍 4. GET /api/productos/{id} — Búsqueda por ID
![GET producto por ID](capturas/3.0_get_id.png)
![GET producto por ID (detalle)](capturas/3.1_get_id.png)

### 🚫 5. GET /api/productos/{id} — Error 404 (ID inexistente)
![GET 404](capturas/3.2_get_id_404.png)

### 🧭 6. GET /api/productos/categoria/{categoria}
![GET categoría 1](capturas/4.0_get_categoria.png)
![GET categoría 2](capturas/4.1_get_categoria.png)

### 🗑️ 7. DELETE /api/productos/{id} — Eliminación exitosa
![DELETE 204](capturas/5.0_delete.png)
![DELETE verificación](capturas/5.1_delete.png)

### ⚠️ 8. DELETE /api/productos/{id} — Error 404 (producto inexistente)
![DELETE error 404](capturas/5.2_delete_404.png)

### 🔄 9. PATCH /api/productos/{id}/stock — Actualización de stock
![PATCH stock 1](capturas/6.0_patch.png)
![PATCH stock 2](capturas/6.1_patch.png)

### ✏️ 10. PUT /api/productos/{id} — Actualización completa
![PUT producto 1](capturas/7.0_put.png)
![PUT producto 2](capturas/7.1_put.png)

### 🗃️ 11. Verificación en H2 — Tabla de productos
En la consola H2 (`http://localhost:8080/h2-console`), se puede visualizar la tabla **PRODUCTO** con los registros actualmente almacenados.  
Esto confirma que los datos fueron creados, actualizados y eliminados correctamente durante las pruebas.
![H2 tabla de productos](capturas/8.0_h2_tabla.png)


### Modelos de request

**ProductoDTO (POST/PUT)**

```json
{
  "nombre": "Mouse gamer RGB",
  "descripcion": "7 botones, 12.000 DPI",
  "precio": 12999.99,
  "stock": 50,
  "categoria": "ELECTRONICA"
}
```

**ActualizarStockDTO (PATCH)**

```json
{ "nuevoStock": 80 }
```

### Modelo de error (ErrorResponse)

```json
{
  "timestamp": "2025-11-12T16:40:06.111345",
  "status": 404,
  "mensaje": "Producto no encontrado con id 9999",
  "ruta": "uri=/api/productos/9999"
}
```

## 🧪 Guía de pruebas (lo que debés capturar)

1. **POST /api/productos** → 201 con objeto creado.
2. **GET /api/productos** → 200 con listado.
3. **GET /api/productos/categoria/ELECTRONICA** → 200 con filtrado.
4. **GET /api/productos/{id_inexistente}** → 404 con `ErrorResponse`.
5. **POST inválido** (por ej. `precio: -1` o `nombre` vacío) → 400 con detalles de validación.
6. **PUT /api/productos/{id}** → 200 actualizado.
7. **PATCH /api/productos/{id}/stock** → 200 stock actualizado.
8. **DELETE /api/productos/{id}** → 204 y luego GET del mismo id → 404.
9. **H2 Console** → `SELECT * FROM PRODUCTO;` mostrando filas.


## 🛡️ Manejo de errores

* Validaciones de DTO con `@Valid` → 400 con listado de campos y mensajes.
* `ProductoNotFoundException` capturada por `@ControllerAdvice` → 404 con JSON estructurado.
* Excepción genérica → 500 con JSON.

## 🔒 Nota de seguridad de dependencias

Se fuerza `commons-lang3` a **3.18.0** para evitar una vulnerabilidad conocida en `3.17.0`.
Override aplicado en `pom.xml`:

```xml
<dependency>
  <groupId>org.apache.commons</groupId>
  <artifactId>commons-lang3</artifactId>
  <version>3.18.0</version>
</dependency>
```

## 💭 Conclusiones

Durante el desarrollo de este trabajo práctico pude reforzar varios conceptos importantes del desarrollo backend con Spring Boot:

- **Capas (Controller / Service / Repository):**  
  Aprendí cómo separar correctamente la lógica de negocio, la comunicación con la base de datos y la exposición de la API.  
  Esto hace que el código sea más ordenado, fácil de mantener y reutilizable.

- **Uso de Swagger:**  
  Me resultó muy útil para probar los endpoints sin usar herramientas externas como Postman.  
  Además, Swagger genera documentación automática, lo que facilita entender y mostrar el funcionamiento de la API.

- **Manejo centralizado de errores:**  
  Implementar un `@ControllerAdvice` me permitió devolver respuestas claras y consistentes ante errores.  
  Esto mejora la experiencia del usuario y simplifica el control de excepciones.

- **Posibles mejoras futuras:**  
  En una próxima iteración podría agregar persistencia con una base de datos MySQL real, validaciones más avanzadas,  
  y tests unitarios para cada capa del sistema.

## 👤 Autor

Gianfranco Guzmán – Legajo: 52663
