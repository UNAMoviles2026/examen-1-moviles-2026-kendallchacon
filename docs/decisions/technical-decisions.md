# Decisiones Técnicas – CoworkSpace App

## 1. Alcance

Las siguientes decisiones y propuestas corresponden a una versión completa del sistema, considerando una posible evolución desde la prueba de concepto hacia una implementación real.

---

## 2. Decisiones Técnicas Principales

### 2.1 Uso de Aplicación Nativa Android

Se decidió desarrollar la aplicación como una app nativa utilizando Kotlin y Jetpack Compose.

Justificación:

- Mejor rendimiento en dispositivos móviles
- Integración directa con funcionalidades del sistema
- Experiencia de usuario más fluida
- Uso de tecnologías modernas recomendadas por Android

---

### 2.2 Uso del Patrón MVVM

Se implementa el patrón MVVM para estructurar la aplicación móvil.

Justificación:

- Separación clara de responsabilidades
- Facilita el mantenimiento
- Permite manejar el estado de forma reactiva
- Compatible con Jetpack Compose

---

### 2.3 Arquitectura Backend por Capas

El backend se diseña con una arquitectura basada en capas:

- Controller
- Service
- Repository

Justificación:

- Permite desacoplar la lógica de negocio del acceso a datos
- Facilita la escalabilidad
- Mejora la organización del código

---

### 2.4 Uso de API REST

Se utiliza una API REST como mecanismo de comunicación entre cliente y servidor.

Justificación:

- Estándar ampliamente utilizado
- Facilita la interoperabilidad
- Permite desacoplar frontend y backend
- Uso de JSON como formato de intercambio

---

## 3. Propuestas de Mejora

### 3.1 Autenticación de Usuarios

Implementar un sistema de autenticación.

Beneficios:

- Identificación de usuarios
- Gestión de reservas personalizadas
- Seguridad del sistema

---

### 3.2 Notificaciones

Agregar notificaciones push.

Beneficios:

- Recordatorios de reservas
- Confirmaciones automáticas
- Mejor interacción con el usuario

---

### 3.3 Sistema de Reseñas

Permitir a los usuarios evaluar espacios.

Beneficios:

- Mejora la toma de decisiones
- Aumenta la confianza
- Retroalimentación para el sistema

---

## 4. Justificación General

Las decisiones tomadas buscan construir un sistema:

- Modular
- Escalable
- Mantenible
- Alineado con buenas prácticas de desarrollo

Estas decisiones permiten evolucionar la aplicación desde una prueba de concepto hacia un sistema completo listo para producción.