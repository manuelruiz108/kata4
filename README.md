# Kata 4 - Servicio web con Javalin

## Objetivo de la entrega
Exponer operaciones de dominio como un servicio web ligero en Java utilizando **Javalin** y **Gson**, aplicando **arquitectura hexagonal** (puertos y adaptadores) para mantener el dominio y los casos de uso desacoplados del servidor HTTP y de la serialización JSON.

## Dependencias y versión de JDK
- **JDK:** Java 26
- **Gestor de dependencias:** Maven (`pom.xml`)
- **Dependencias principales:**
  - `io.javalin:javalin:7.2.4` (servidor web y enrutamiento HTTP)
  - `com.google.code.gson:gson:2.15.0` (serialización y deserialización JSON)
  - `org.slf4j:slf4j-simple:2.0.17` (logs de arranque del servidor)
  - `org.junit.jupiter:junit-jupiter:5.11.4` (pruebas unitarias sin levantar el servidor)

 ## Como compilar

Ejecutar src/main/java/software/ulpgc/katas/main.java

## Estructura de la entrega y clases principales
El proyecto se organiza siguiendo puertos y adaptadores bajo `src/main/java/software/ulpgc/katas`:

- **`domain`**: lógica y reglas del dominio sin dependencias externas.
  - `FibonacciSeries`: calcula la serie de Fibonacci y valida el rango ($0 \le n \le 46$).
  - `Book` y `BookNotFoundException`: entidad de libro y excepción cuando no existe un identificador.
- **`ports`**: interfaces que definen los contratos de entrada y salida.
  - `UseCase`, `SeriesSerializer` y `BookRepository`.
- **`usecases`**: casos de uso de la aplicación.
  - `FibonacciCalculationUseCase`, `GetBooksUseCase`, `CreateBookUseCase` y `UpdateBookUseCase`.
- **`adapters`**: adaptadores de entrada HTTP (Javalin) y de salida (JSON y persistencia en memoria).
  - `JsonSeriesSerializer`, `InMemoryBookRepository` y `EndPoint`.
  - `endpoints/FibonacciEndPoint`, `endpoints/HolaEndPoint`, `endpoints/GetBooksEndPoint`, `endpoints/CreateBookEndPoint`, `endpoints/UpdateBookEndPoint`.
- **`Main`**: punto de entrada que instancia los adaptadores, casos de uso y registra las rutas en Javalin.

## Puerto, métodos, rutas y ejemplos de uso
El servidor escucha en el puerto **`8081`** (`http://localhost:8081`). Todas las respuestas de datos y errores devuelven cabecera `Content-Type: application/json`.

### 1. Consultar serie de Fibonacci (`GET /fibonacci?n={valor}`)
- **Parámetro de consulta:** `n` (entero obligatorio entre `0` y `46`).
- **Ejemplo válido (`200 OK`):**
  ```bash
  curl -i "http://localhost:8081/fibonacci?n=6"
  ```
  Respuesta:
  ```json
  [0,1,1,2,3,5]
  ```
- **Ejemplo inválido (`400 Bad Request`):**
  ```bash
  curl -i "http://localhost:8081/fibonacci?n=-2"
  ```
  Respuesta:
  ```json
  {"error":"El parámetro 'n' debe estar entre 0 y 46"}
  ```

### 2. Crear un libro (`POST /libros`)
- **Cuerpo esperado (JSON):** `{"title": "string", "author": "string"}` (ambos obligatorios).
- **Ejemplo válido (`201 Created`):**
  ```bash
  curl -i -X POST http://localhost:8081/libros \
    -H "Content-Type: application/json" \
    -d '{"title":"El Quijote","author":"Cervantes"}'
  ```
  Respuesta:
  ```json
  {"id":"1","title":"El Quijote","author":"Cervantes"}
  ```
- **Ejemplo inválido (`400 Bad Request`):**
  ```bash
  curl -i -X POST http://localhost:8081/libros \
    -H "Content-Type: application/json" \
    -d '{"title":""}'
  ```
  Respuesta:
  ```json
  {"error":"El título y el autor son obligatorios"}
  ```

### 3. Listar libros (`GET /libros`)
- **Ejemplo válido (`200 OK`):**
  ```bash
  curl -i http://localhost:8081/libros
  ```
  Respuesta:
  ```json
  [{"id":"1","title":"El Quijote","author":"Cervantes"}]
  ```

### 4. Actualizar un libro (`PUT /libros/{id}`)
- **Parámetro de ruta:** `id` del libro existente.
- **Cuerpo esperado (JSON):** `{"title": "string", "author": "string"}`.
- **Ejemplo válido (`200 OK`):**
  ```bash
  curl -i -X PUT http://localhost:8081/libros/1 \
    -H "Content-Type: application/json" \
    -d '{"title":"Don Quijote de la Mancha","author":"Miguel de Cervantes"}'
  ```
  Respuesta:
  ```json
  {"id":"1","title":"Don Quijote de la Mancha","author":"Miguel de Cervantes"}
  ```
- **Ejemplo de recurso inexistente (`404 Not Found`):**
  ```bash
  curl -i -X PUT http://localhost:8081/libros/999 \
    -H "Content-Type: application/json" \
    -d '{"title":"1984","author":"Orwell"}'
  ```
  Respuesta:
  ```json
  {"error":"No existe ningún libro con id: 999"}
  ```

  ## Enlace
https://drive.google.com/file/d/1K88nMBDrhfv3jxIc4SHjebakPzYYbFNa/view?usp=sharing
  ## Pruebas
<img width="751" height="132" alt="image" src="https://github.com/user-attachments/assets/a8cbc7a2-d0e3-43c4-8396-0f56eb792b02" />
<img width="751" height="133" alt="image" src="https://github.com/user-attachments/assets/62c5fd2b-8138-4e0a-8294-5675ffc1dc48" />
<img width="682" height="135" alt="image" src="https://github.com/user-attachments/assets/4f0002f7-0682-4033-83c0-44e90dc6dcac" />
<img width="1488" height="138" alt="image" src="https://github.com/user-attachments/assets/711d56d6-47c9-462d-a3f6-07992701549f" />



  
