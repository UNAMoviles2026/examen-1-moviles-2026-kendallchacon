# CoworkSpace – Mobile Application

## Descripción

CoworkSpace es una aplicación móvil nativa desarrollada con Kotlin y Jetpack Compose, que permite a los usuarios explorar espacios de coworking, visualizar detalles y gestionar reservas de forma sencilla.

El sistema está diseñado siguiendo una arquitectura basada en MVVM y una estructura modular, separando claramente la interfaz de usuario, la lógica de presentación y el acceso a datos.

---

## Objetivo

El objetivo de este proyecto es demostrar:

- Diseño de interfaces móviles modernas
- Uso de Jetpack Compose
- Aplicación de arquitectura MVVM
- Separación de responsabilidades
- Documentación técnica estructurada

---

## Arquitectura

La aplicación sigue el patrón **MVVM (Model – View – ViewModel)**:

- **UI (View):** Pantallas construidas con Jetpack Compose
- **ViewModel:** Manejo de estado y lógica de presentación
- **Model / Repository:** Representación y acceso a datos

Además, el sistema contempla una arquitectura backend por capas:

- Controller
- Service
- Repository
- Base de datos

---

## Funcionalidades

- Listado de espacios de coworking
- Visualización de detalles de cada espacio
- Indicador de disponibilidad
- Interfaz basada en componentes reutilizables
- Navegación entre pantallas
- Barra de navegación inferior (BottomBar)

---

## Tecnologías utilizadas

- Kotlin
- Jetpack Compose
- Material 3
- Navigation Compose

---

## Estructura del proyecto

```txt
/app
/docs
  /architecture
  /backend
  /api
  /ui
  /decisions
README.md
```
