# Tempo Backend

Backend del sistema **Tempo**, desarrollado con **Spring Boot**, siguiendo una **arquitectura hexagonal (Clean Architecture)** para garantizar mantenibilidad, escalabilidad y separación clara de responsabilidades. El servicio gestiona transacciones financieras y expone una **API REST** consumida por el frontend.

---

##  Tecnologías utilizadas

- **Java 17**
- **Spring Boot**
- **Spring Web**
- **Spring Data JPA**
- **Hibernate**
- **PostgreSQL**
- **Swagger / OpenAPI**
- **Docker**
- **Docker Compose**

---

## 📦 Funcionalidades

- **Crear transacciones**
- **Listar transacciones**
- **Validación de reglas de negocio**
- **Manejo global de excepciones**
- **Documentación automática con Swagger**
- **Persistencia desacoplada** mediante puertos y adaptadores

---

##  Arquitectura

El proyecto implementa **Arquitectura Hexagonal (Ports & Adapters)**, separando el dominio de la infraestructura y evitando dependencias innecesarias. El **dominio** no depende de frameworks, los **casos de uso** orquestan la lógica, la **infraestructura** implementa adaptadores externos y la comunicación se realiza mediante **puertos (interfaces)**.

---

## Estructura del proyecto

```text
src/main/java/org/project/tempo/tempo
├── TempoApplication.java
├── application
│   └── transaction
│        └── usecase
│           ├── CreateTransactionUseCase.java
│           └── GetTransactionsUseCase.java
├── domain
│   └── transaction
│       ├── model
│       │   └── Transaction.java
│       ├── port
│       │   ├── in
│       │   │   ├── CreateTransactionPort.java
│       │   │   └── GetTransactionsPort.java
│       │   └── out
│       │       └── TransactionRepositoryPort.java
│       └── exception
│           └── TransactionException.java
├── infrastructure
│   └── transaction
│       ├── adapter
│       │   ├── in
│       │   │   │── TransactionController.java
│       │   │   └── dto
│       │   │           │── ResponseDTO.java
│       │   │           └── TransactionDTO.java    
│       │   └── out
│       │       └── JpaTransactionRepository.java
│       └── config
│           └── TransactionConfig.java
└── resources
```

---

## Flujo de la aplicación

1.  El **Controller** recibe la petición HTTP.
2.  Se comunica con un **Use Case** (capa de aplicación).
3.  El Use Case ejecuta la **lógica de negocio**.
4.  El repositorio es accedido mediante un **port out**.
5.  El **adaptador JPA** implementa el acceso a datos.

---

## Endpoints principales

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| **GET** | `/api/transaction` | Listar transacciones |
| **POST** | `/api/transaction` | Crear una transacción |

---

## Ejemplo de respuesta

```json
{
  "status": 200,
  "data": [
    {
      "id": 1,
      "amount": 100,
      "transactionTrade": "INGRESO",
      "nameTempista": "Juan",
      "transactionDate": "2026-02-11T03:39:36.08"
    }
  ]
}
```

---

## Documentación Swagger

La documentación está disponible en: `http://localhost:8080/swagger-ui/index.html`

---

## Variables de entorno

- `DB_HOST=tempo-db`
- `DB_PORT=5432`
- `DB_NAME=tempodb`
- `DB_USER=admin`
- `DB_PASSWORD=123456`

---

## Ejecución en local (sin Docker)

Ejecuta el siguiente comando en la terminal:
`./gradlew bootRun`

La aplicación estará disponible en: `http://localhost:8080`

---

## Ejecución con Docker

Ejecuta el comando:

``` build 
docker-compose up --build
```