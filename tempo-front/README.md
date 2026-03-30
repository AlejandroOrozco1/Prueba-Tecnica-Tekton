
# Tempo Frontend

Frontend del sistema Tempo, desarrollado con React y Vite, siguiendo una arquitectura basada en features para mejorar la organización, escalabilidad y mantenibilidad del código. La aplicación consume la API REST del backend y presenta una interfaz moderna y responsiva.

---

## Tecnologias utilizadas

- React
- Vite
- JavaScript
- Axios
- CSS puro
- Docker
- Nginx

---

## Funcionalidades

- Listado de transacciones.
- Creación de transacciones mediante formulario modal.
- Validación de formularios en frontend.
- Consumo de API REST con Axios.
- Manejo de estados de carga y error.
- Interfaz limpia y responsiva.

---

## Arquitectura Frontend

El proyecto utiliza una arquitectura por features, donde cada dominio funcional agrupa sus componentes, hooks, servicios y utilidades relacionadas. Esto evita carpetas genéricas infladas y facilita el crecimiento del proyecto.

Principios aplicados:
- Agrupación por dominio funcional.
- Separación de responsabilidades.
- Reutilización de lógica mediante hooks.
- Bajo acoplamiento entre capas.

---

## Estructura del proyecto

```text
src/
├── api/
│   └── axiosClient.js
├── features/
│   └── transactions/
│       ├── components/
│       │   ├── TransactionForm.jsx
│       │   └── TransactionList.jsx
│       ├── hooks/
│       │   └── useTransactionStore.js
│       ├── services/
│       │   └── transactionService.js
│       └── validators.js
├── pages/
│   └── ClientDashboard.jsx
├── App.jsx
├── main.jsx
└── index.css
```

---

## Flujo de la aplicación

1. El usuario interactúa con la vista (ClientDashboard).
2. Los componentes de la feature transactions renderizan la información.
3. Los hooks gestionan estado y lógica de negocio del frontend.
4. Los servicios consumen la API mediante Axios.
5. Los validadores aseguran datos correctos antes del envío.

---

## Variables de entorno

Crear un archivo .env en la raíz del proyecto:

VITE_API_URL=http://localhost:8080/api

---

## Ejecutar en desarrollo

Ejecuta los siguientes comandos en tu terminal:

1. Instalar dependencias:
   npm install

2. Iniciar el servidor de desarrollo:
   npm run dev

La aplicación estará disponible en: http://localhost:5173

---

## Ejecución con Docker

1. Construir la imagen:
``` build
docker build -t tempo-web .
```

2. Ejecutar el contenedor:
```build
   docker run -p 5173:80 tempo-web
```