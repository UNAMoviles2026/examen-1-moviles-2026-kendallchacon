# Diseño Backend – CoworkSpace App

## 1. Descripción General

El backend del sistema se diseña siguiendo una arquitectura por capas, permitiendo una separación clara de responsabilidades entre el manejo de solicitudes, la lógica de negocio y el acceso a datos.

Esta arquitectura facilita el mantenimiento, escalabilidad e integración con la aplicación móvil mediante una API REST.

---

## 2. Arquitectura por Capas

El backend se organiza en las siguientes capas:

- Controller
- Service
- Repository
- Base de Datos

---

## 3. Descripción de Capas

### 3.1 Controller

La capa Controller es la encargada de recibir las solicitudes HTTP provenientes de la aplicación móvil.

Responsabilidades:

- Exponer endpoints REST (GET, POST, PUT, DELETE)
- Validar la estructura de las solicitudes
- Manejar códigos de respuesta HTTP
- Delegar la lógica al Service

Ejemplo:
- Crear reserva
- Obtener espacios disponibles

---

### 3.2 Service

La capa Service contiene la lógica de negocio del sistema.

Responsabilidades:

- Validar reglas de negocio
- Gestionar operaciones del sistema
- Coordinar procesos (ej: reservas)
- Aplicar restricciones (disponibilidad de espacios)

Ejemplo:
- Verificar si un espacio está disponible
- Calcular duración de una reserva
- Validar conflictos de horario

---

### 3.3 Repository

La capa Repository se encarga del acceso a los datos.

Responsabilidades:

- Consultar la base de datos
- Realizar operaciones CRUD
- Abstraer la persistencia de datos

Ejemplo:
- Buscar espacios
- Guardar reservas
- Consultar disponibilidad

---

### 3.4 Base de Datos

La base de datos almacena la información principal del sistema.

Entidades principales:

- Usuarios
- Espacios de coworking
- Reservas

---

## 4. Flujo de una Solicitud

1. El cliente (app móvil) envía una solicitud HTTP.
2. El Controller recibe la solicitud.
3. El Controller valida y envía la petición al Service.
4. El Service aplica la lógica de negocio.
5. El Repository accede a la base de datos.
6. Se retorna la información al cliente.

---

## 5. Comunicación con el Cliente

La comunicación entre la aplicación móvil y el backend se realiza mediante:

- API REST
- Protocolo HTTPS
- Formato JSON

---

## 6. Justificación Técnica

Se eligió esta arquitectura porque:

- Permite una separación clara de responsabilidades.
- Facilita el mantenimiento del sistema.
- Mejora la escalabilidad.
- Permite integrar fácilmente nuevas funcionalidades.
- Es un estándar ampliamente utilizado en aplicaciones modernas.