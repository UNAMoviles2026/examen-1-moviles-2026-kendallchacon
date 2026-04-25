# Arquitectura del Sistema – CoworkSpace App

## 1. Tipo de Aplicación

La solución propuesta corresponde a una aplicación móvil nativa para Android, desarrollada utilizando Kotlin y Jetpack Compose.

Este enfoque es adecuado ya que el sistema está orientado a usuarios móviles que requieren explorar espacios de coworking de forma rápida y eficiente. El desarrollo nativo permite un mejor rendimiento, una interfaz más fluida y acceso directo a funcionalidades del dispositivo como navegación, notificaciones y manejo de estado.

Esta aplicación se desarrolla como una **Prueba de Concepto (PoC)**, por lo tanto no incluye integración real con backend ni persistencia de datos. Toda la información se maneja mediante datos simulados (mock data).

---

## 2. Patrón de Arquitectura

El sistema utiliza el patrón **MVVM (Model – View – ViewModel)**, recomendado oficialmente para aplicaciones Android con Jetpack Compose.

### Aplicación del patrón

- **View (UI):** Pantallas y componentes desarrollados con Jetpack Compose.
- **ViewModel:** Encargado de manejar el estado de la interfaz y la lógica de presentación mediante StateFlow.
- **Model:** Representación de datos y repositorio que abstrae el acceso a la información (mock data en esta PoC).

### Justificación

- Permite una separación clara de responsabilidades.
- Evita lógica de negocio en la UI.
- Facilita mantenimiento y escalabilidad.
- Permite integrar fácilmente un backend real en el futuro.

---

## 3. Diagrama de Arquitectura

![Diagrama de Arquitectura](./architecture-diagram.png)

## 4. Explicación del Diagrama

El diagrama representa la arquitectura completa del sistema, separando claramente el cliente móvil y el backend conceptual.

### Aplicación móvil (Cliente)

La aplicación sigue el patrón MVVM:

- **UI (Pantallas):** Muestra la información al usuario.
- **ViewModel:** Maneja el estado, eventos y lógica de presentación.
- **Repository (Cliente):** Abstrae el acceso a datos.
- **API Service:** Encargado de realizar solicitudes HTTP (conceptualmente, usando Retrofit).

---

### Comunicación

La comunicación entre la aplicación móvil y el backend se realiza mediante:

- **API REST**
- Protocolo **HTTPS**
- Formato de datos **JSON**

En esta PoC, esta comunicación es simulada.

---

### Backend (Conceptual)

El backend sigue una arquitectura por capas:

- **Controller:**
    - Expone endpoints REST
    - Valida las solicitudes

- **Service:**
    - Contiene la lógica de negocio
    - Aplica reglas y validaciones

- **Repository:**
    - Accede a la base de datos
    - Realiza consultas y persistencia

---

### Base de Datos

La base de datos (conceptual) almacena la información principal del sistema:

- Usuarios
- Espacios de coworking
- Reservas

---

## 5. Flujo General del Sistema

1. El usuario abre la aplicación móvil.
2. Se muestra un listado de espacios (datos simulados).
3. El usuario selecciona un espacio.
4. Se navega a la pantalla de detalle.
5. El usuario puede iniciar una reserva.
6. En un sistema real, se enviaría una solicitud al backend mediante API REST.

---

## 6. Justificación Técnica

Se eligió esta arquitectura porque:

- Permite una separación clara entre cliente y backend.
- Facilita el mantenimiento del sistema.
- Permite escalar fácilmente a una implementación real.
- Sigue buenas prácticas de desarrollo móvil y backend.

Esta estructura cumple con los principios de modularidad, reutilización y claridad requeridos en el desarrollo de aplicaciones modernas.