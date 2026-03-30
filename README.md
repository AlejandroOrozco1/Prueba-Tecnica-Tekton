# Tempo — Sistema de Gestión de Transacciones

Aplicación fullstack para registrar, editar y eliminar transacciones de cuentas de Tenpistas.

**Stack:** Spring Boot 3 · React 19 · PostgreSQL 16 · Docker Compose

---

## Índice

1. [Descripción del proyecto](#descripción-del-proyecto)
2. [Arquitectura](#arquitectura)
3. [Requisitos previos](#requisitos-previos)
4. [Ejecución con Docker Compose](#ejecución-con-docker-compose)
5. [Ejecución local (sin Docker)](#ejecución-local-sin-docker)
6. [API Reference](#api-reference)
7. [Swagger UI](#swagger-ui)
8. [Variables de entorno](#variables-de-entorno)
9. [Pruebas unitarias](#pruebas-unitarias)
10. [Docker Hub](#docker-hub)

---

## Descripción del proyecto

Tempo permite gestionar transacciones financieras de Tenpistas con las siguientes funcionalidades:

- Crear, listar, editar y eliminar transacciones.
- Validación de reglas de negocio: monto no negativo, fecha no futura, máximo 100 transacciones por Tenpista.
- Rate limiting: máximo **3 requests por minuto** por IP de cliente (HTTP 429 al excederse).
- Documentación interactiva con Swagger UI.

---

## Arquitectura

El backend implementa **Arquitectura Hexagonal (Ports & Adapters)**:

```
domain/          → Modelo de negocio y puertos (interfaces)
application/     → Casos de uso
infrastructure/  → Adaptadores HTTP (controllers) y persistencia (JPA)
```

El frontend usa **React Query** para fetching con caché y **feature-based structure**:

```
features/transactions/
  components/   → TransactionForm, TransactionList
  hooks/        → useTransactionStore (React Query)
  services/     → llamadas axios
```

---

## Requisitos previos

- Docker 20+ y Docker Compose v2+
- (Solo para ejecución local) Java 17+, Gradle 8+, Node.js 18+, PostgreSQL 16+

---

## Ejecución con Docker Compose

Desde la raíz del proyecto:

```bash
docker compose up --build
```

Servicios disponibles:

| Servicio     | URL                          |
|--------------|------------------------------|
| Frontend     | http://localhost:5173         |
| Backend API  | http://localhost:8080         |
| Swagger UI   | http://localhost:8080/swagger-ui/index.html |
| PostgreSQL   | localhost:5433               |

Para detener:

```bash
docker compose down
```

Para detener eliminando la base de datos:

```bash
docker compose down -v
```

---

## Ejecución local (sin Docker)

### Base de datos

Crear una base de datos PostgreSQL:

```sql
CREATE DATABASE tempodb;
CREATE USER admin WITH PASSWORD '123456';
GRANT ALL PRIVILEGES ON DATABASE tempodb TO admin;
```

### Backend

```bash
cd tempo
./gradlew bootRun
```

La aplicación levanta en `http://localhost:8080`.

Variables de entorno opcionales (tienen defaults para local):

```bash
DB_HOST=localhost  DB_PORT=5433  DB_NAME=tempodb  DB_USER=admin  DB_PASSWORD=123456
```

### Frontend

```bash
cd tempo-front
cp .env.example .env   # o crear .env con el contenido indicado abajo
npm install
npm run dev
```

Contenido del archivo `.env`:

```
VITE_API_URL=http://localhost:8080/api/v1
```

Frontend disponible en `http://localhost:5173`.

---

## API Reference

Base URL: `http://localhost:8080/api/v1`

Todas las respuestas tienen la estructura:

```json
{
  "status": 200,
  "data": { ... }
}
```

---

### `GET /transaction`

Lista todas las transacciones.

**Response 200:**
```json
{
  "status": 200,
  "data": [
    {
      "id": 1,
      "amount": 5000,
      "transactionTrade": "Supermercado",
      "nameTempista": "Juan Pérez",
      "transactionDate": "2024-06-01T10:30:00"
    }
  ]
}
```

---

### `POST /transaction`

Crea una nueva transacción.

**Request body:**
```json
{
  "amount": 5000,
  "transactionTrade": "Supermercado",
  "nameTempista": "Juan Pérez",
  "transactionDate": "2024-06-01T10:30:00"
}
```

**Validaciones:**
- `amount`: obligatorio, ≥ 0
- `transactionTrade`: obligatorio, no vacío
- `nameTempista`: obligatorio, no vacío
- `transactionDate`: obligatorio, debe ser fecha pasada (anterior al momento actual)
- El Tenpista no puede superar **100 transacciones** (HTTP 409)

**Response 200:** transacción creada con `id` asignado.

**Response 400:** errores de validación por campo.

**Response 409:** límite de transacciones alcanzado.

---

### `PUT /transaction/{id}`

Actualiza una transacción existente.

**Path param:** `id` — ID de la transacción.

**Request body:** igual que `POST /transaction`.

**Response 200:** transacción actualizada.

**Response 409:** transacción no encontrada.

---

### `DELETE /transaction/{id}`

Elimina una transacción.

**Path param:** `id` — ID de la transacción.

**Response 200:**
```json
{
  "status": 200,
  "data": "Transacción eliminada correctamente"
}
```

**Response 409:** transacción no encontrada.

---

### Rate Limiting

Todas las rutas bajo `/api/v1/` están sujetas a un límite de **3 requests por minuto por IP**.

**Response 429:**
```json
{
  "status": 429,
  "data": "Límite de solicitudes excedido. Máximo 3 por minuto."
}
```

---

## Swagger UI

Documentación interactiva disponible en:

```
http://localhost:8080/swagger-ui/index.html
```

---

## Variables de entorno

### Backend

| Variable      | Default     | Descripción                |
|---------------|-------------|----------------------------|
| `PORT`        | `8080`      | Puerto del servidor        |
| `DB_HOST`     | `localhost` | Host de PostgreSQL         |
| `DB_PORT`     | `5433`      | Puerto de PostgreSQL       |
| `DB_NAME`     | `tempodb`   | Nombre de la base de datos |
| `DB_USER`     | `admin`     | Usuario de la base de datos|
| `DB_PASSWORD` | `123456`    | Contraseña                 |

### Frontend

| Variable        | Descripción                        |
|-----------------|------------------------------------|
| `VITE_API_URL`  | URL base de la API (sin `/` final) |

---

## Pruebas unitarias

```bash
cd tempo
./gradlew test
```

Los reportes HTML se generan en `tempo/build/reports/tests/test/index.html`.

Cobertura de pruebas:
- `CreateTransactionUsecase` — happy path, límite de 100, error inesperado
- `GetTransactionUseCase` — lista con resultados, lista vacía
- `UpdateTransactionUseCase` — actualización exitosa, ID inexistente
- `DeleteTransactionUseCase` — eliminación exitosa, ID inexistente
- `TransactionController` — POST, GET, PUT, DELETE con MockMvc

---

## Docker Hub

Imagen del backend publicada en Docker Hub:

```
docker pull <tu-usuario>/tempo-api:latest
```

> Reemplazar `<tu-usuario>` con el usuario de Docker Hub donde se publicó la imagen.


Este documento describe cómo ejecutar el sistema **Tempo** completo (**Backend + Frontend + Base de Datos**) utilizando **Docker Compose**, siguiendo una arquitectura clara y nombres de servicios consistentes.

## Servicios incluidos

El entorno Docker levanta los siguientes servicios:

*   **tempo-db**: Base de datos PostgreSQL.
*   **tempo-api**: Backend (API REST desarrollada con Spring Boot).
*   **tempo-web**: Frontend (Aplicación web desarrollada con React y Vite).

Todos los servicios se ejecutan dentro de la misma red Docker para permitir la comunicación interna entre ellos.

## Requisitos previos

Antes de ejecutar el proyecto, asegúrese de tener instalado:

*   Docker (versión 20 o superior).
*   Docker Compose (v2 o superior).

Puede verificar la instalación con los siguientes comandos:

```bash
docker --version
docker compose version
```

## Estructura esperada del proyecto

```text
tempo_project/
├── tempo/
│   ├── Dockerfile
│   └── src/
├── tempo-front/
│   ├── Dockerfile
│   ├── .env
│   └── src/
└── docker-compose.yml
```


## Variables de entorno

### Backend (tempo-api)

El backend utiliza las siguientes variables de entorno para conectarse a la base de datos PostgreSQL:

*   DB_HOST=tempo-db
*   DB_PORT=5432
*   DB_NAME=tempodb
*   DB_USER=admin
*   DB_PASSWORD=123456

Estas variables son inyectadas directamente desde el archivo `docker-compose.yml`.

### Frontend (tempo-web)

El frontend utiliza un archivo `.env` ubicado en la carpeta `tempo-front/`:

*   VITE_API_URL=http://tempo-api:8080/api

Este valor permite que el frontend consuma la API del backend dentro de la red Docker.

## Ejecución con Docker Compose

Desde la raíz del proyecto, ejecutar el siguiente comando:

```bash
docker compose up --build
```

Este comando realizará automáticamente las siguientes acciones:

1.  Construirá las imágenes del backend y del frontend.
2.  Iniciará el contenedor de PostgreSQL (tempo-db).
3.  Esperará a que la base de datos esté lista (healthcheck).
4.  Levantará el backend (tempo-api).
5.  Levantará el frontend (tempo-web).

## Detener los servicios

Para detener todos los contenedores:

```bash
docker compose down
```

Para detener los contenedores y eliminar los volúmenes (incluyendo la base de datos):

```bash
docker compose down -v
```

## URLs disponibles

Una vez levantado el entorno, los servicios estarán disponibles en:

*   **Frontend**: http://localhost:5173
*   **Backend**: http://localhost:8080
*   **API**: http://localhost:8080/api
*   **Swagger**: http://localhost:8080/swagger-ui/index.html

## Verificación de contenedores

Para verificar que los contenedores estén en ejecución:

```bash
docker compose ps
```

Para ver los logs de un servicio específico:

```bash
docker compose logs tempo-api
docker compose logs tempo-web
docker compose logs tempo-db
```