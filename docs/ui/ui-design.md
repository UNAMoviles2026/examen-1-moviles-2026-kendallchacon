# Diseño de Interfaz de Usuario – CoworkSpace App

## 1. Estructura General de la Interfaz

La aplicación móvil está compuesta por dos pantallas principales:

- Pantalla de listado de espacios
- Pantalla de detalle de espacio

Ambas pantallas comparten una estructura común basada en el componente Scaffold, permitiendo mantener consistencia visual y navegación uniforme.

---

## 2. Pantallas Principales

### 2.1 SpaceListScreen (Listado de espacios)

Esta pantalla muestra los espacios de coworking disponibles.

Características:

- Uso de LazyColumn para listas dinámicas
- Cada elemento se muestra mediante un componente reutilizable (SpaceCard)
- Permite seleccionar un espacio para ver más detalles

Información mostrada:

- Nombre del espacio
- Ubicación
- Precio por hora
- Capacidad
- Disponibilidad

---

### 2.2 SpaceDetailScreen (Detalle del espacio)

Esta pantalla muestra la información completa de un espacio seleccionado.

Características:

- Imagen del espacio
- Descripción
- Información detallada
- Botón para realizar reserva

Información mostrada:

- Nombre
- Ubicación
- Capacidad
- Precio
- Disponibilidad
- Descripción

---

## 3. Componentes Utilizados

Los principales componentes de Jetpack Compose utilizados son:

- Scaffold → estructura base de la pantalla
- LazyColumn → listas de elementos
- Card → representación visual de espacios
- Text → contenido textual
- Image → imágenes de espacios
- Button → acciones del usuario
- Row / Column / Box → organización del layout
- Modifier → control de estilo y disposición

---

## 4. Componentes Reutilizables

Se definieron componentes reutilizables para mejorar la organización y evitar duplicación de código:

- **SpaceCard**
    - Representa un espacio en la lista
    - Se reutiliza en diferentes vistas

- **InfoRow**
    - Muestra información en formato etiqueta-valor
    - Ejemplo: "Capacidad: 10 personas"

- **BottomNavigationBar**
    - Permite navegación entre secciones
    - Mantiene consistencia visual

- **AvailabilityBadge**
    - Indica si un espacio está disponible o no

---

## 5. Organización de la UI

La interfaz sigue una organización basada en:

- **Screens (pantallas):** representan vistas completas
- **Components (componentes):** elementos reutilizables

Esta separación permite:

- Mejor mantenimiento
- Mayor claridad en el código
- Reutilización de elementos

---

## 6. Experiencia de Usuario (UX)

El diseño de la interfaz busca:

- Mostrar información clara y relevante
- Permitir navegación sencilla entre pantallas
- Facilitar la comparación de espacios
- Reducir la cantidad de pasos para realizar una acción

---

## 7. Justificación del Diseño

Se eligió este enfoque porque:

- Jetpack Compose permite construir interfaces declarativas y modernas
- Los componentes reutilizables mejoran la mantenibilidad
- La separación en pantallas y componentes facilita la escalabilidad
- Se sigue una estructura estándar en aplicaciones móviles modernas