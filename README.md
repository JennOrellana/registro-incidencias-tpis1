# Registro de Incidencias

## Propósito
Esta aplicación está diseñada para registrar, clasificar y realizar el seguimiento de incidencias técnicas en un entorno de producción de software, asegurando un control eficiente de los problemas reportados.

## Herramientas Utilizadas
* **IDE:** Android Studio
* **Lenguaje:** Kotlin
* **Diseño de Interfaz:** Jetpack Compose
* **Control de Versiones:** Git y GitHub

## Estado Actual
* **Implementado:** Proyecto base estructurado, pantalla inicial funcional desarrollada durante la Semana 2.
* **Pendiente:** Integración de eventos de interfaz, gestión del ciclo de vida y persistencia de datos en las próximas unidades.

## Cómo abrir el proyecto
1. Clonar o descargar este repositorio.
2. Abrir Android Studio.
3. Seleccionar **File > Open** y buscar la carpeta del proyecto.
4. Esperar a que Gradle sincronice los archivos y ejecutar en un emulador o dispositivo físico.

## Identificación Académica
* **Universidad:** Universidad Tecnológica de El Salvador (UTEC)
* **Materia:** Técnicas de Producción Industrial de Software I · Ciclo 02-2026
* **Estudiante:** Jenny Portillo

## Avance Semana 06: Interacción y Estado en Compose
* **Implementación de Estado:** Se utilizaron los delegados `remember` y `mutableStateOf` para crear variables de memoria capaces de retener datos durante la recomposición de la interfaz.
* **Componentes Interactivos:** Se migraron los textos estáticos a elementos de entrada de datos `OutlinedTextField` para capturar el título y la descripción de las incidencias de forma reactiva.
* **Manejo de Eventos:** Se programó el evento `onClick` del componente `Button` para capturar la información del estado local y proyectar una retroalimentación dinámica en pantalla.

## Avance Semana 07: Primer Avance de Investigación
* **Entregable:** Documentación conceptual de la necesidad, definición del usuario meta (Estudiantes UTEC) y especificación de los 4 requerimientos iniciales del sistema móvil.
* **Estado Técnico:** Pantalla interactiva completamente funcional verificada bajo emulación en tiempo real.

## Avance Semana 10: Teclado y Pantalla Táctica en RegistroIncidencias
* **Teclado Contextual:** Se implementaron opciones avanzadas de teclado (`KeyboardOptions`) en el campo de texto de Título, configurando la capitalización automática de oraciones (`KeyboardCapitalization.Sentences`) y un botón de acción IME dinámico (`ImeAction.Next`) para agilizar el flujo de navegación del usuario.
* **Interacción Táctil Integrada:** Se diseñó un selector de prioridades interactivo (Alta, Media, Baja) utilizando componentes de alto nivel `Card` y modificadores de contacto directo (`Modifier.clickable`), evitando sobrecargar el sistema con gestos complejos innecesarios.
* **Retroalimentación de Estado:** Se vinculó el estado reactivo de Compose para modificar en tiempo real el color de fondo de la prioridad seleccionada y proyectar un mensaje descriptivo inmediato en la base del formulario, confirmando al usuario la persistencia visual de sus elecciones táctiles.

## Avance Semana 11: Integración de Sensores de Movimiento
- **Sensor Utilizado:** Acelerómetro de hardware (`Sensor.TYPE_ACCELEROMETER`) gestionado de forma segura mediante un bloque acoplado de ciclo de vida reactivo (`DisposableEffect`).
- **Propósito Funcional:** Implementación de un mecanismo de interacción cinética (gesto de agitación o *shake*). Al detectar una aceleración que supera el umbral vectorial de 12 m/s², las variables de estado local (`titulo`, `descripcion`, `prioridad`) se restablecen automáticamente a sus valores iniciales, optimizando la agilidad de descarte de datos en el campo de trabajo.
- **Manejo de Excepciones:** Se incorporó un sistema de validación condicional interactiva mediante el operador de casteo seguro (`as? SensorManager`). En entornos virtuales donde el sensor físico no se encuentre disponible (como la herramienta Compose Preview), la aplicación conmuta su estado visual a un contenedor de error controlado, evitando el colapso del hilo principal de ejecución (`NullPointerException`).
- **Verificación Técnica:** Validado bajo emulación activa y simulación de aceleración tridimensional, comprobando la limpieza inmediata de las variables de memoria retenidas.

### Semana 14: Instrumentación del Ciclo de Vida (Actual)
Para esta entrega, modifiqué la clase principal `MainActivity.kt` para auditar y entender el comportamiento real del sistema operativo Android.
*   Implementé logs de telemetría nativos con `Log.d` en los callbacks principales: `onCreate`, `onStart`, `onResume`, `onPause`, `onStop` y `onDestroy`.
*   Toda la salida se puede monitorear de forma limpia en la ventana de **Logcat** aplicando el filtro oficial: `TPIS1_LIFECYCLE`.

## Avance Semana 16: Estado de pantalla con ViewModel
- **Gestión de Estado:** Se implementó la clase `IncidenciaViewModel` (heredando de `ViewModel`) para separar la lógica de estado de la interfaz gráfica.
- **Persistencia de Datos:** Se trasladaron las variables del formulario (`titulo` y `prioridad`) hacia el contenedor de estado. Los eventos de la interfaz, como la entrada de texto y la selección táctil, se conectaron a las funciones del ViewModel, logrando que la información sobreviva a los cambios de configuración (rotación de pantalla) sin perder los datos ingresados.

## Avance Semana 18: Persistencia Local con Room (Integración Final)
- **Modelado de Datos:** Se implementó la entidad `Incidencia`, la interfaz `IncidenciaDao` (con operaciones de inserción y consulta reactiva con `Flow`) y la base de datos `AppDatabase` bajo una instancia única con `Room.databaseBuilder`.
- **Integración Reactiva:** Se conectó `IncidenciaViewModel` con Room ejecutando el guardado de registros mediante corrutinas (`viewModelScope.launch`) y observando la lista persistida en Jetpack Compose con `collectAsState`.
- **Verificación de Persistencia:** Comprobado en emulador cerrando por completo la aplicación y reabriéndola, confirmando la recuperación íntegra de las incidencias almacenadas.

# RegistroIncidencias

Aplicación móvil desarrollada en Android con Kotlin y Jetpack Compose para el registro y seguimiento local de incidencias técnicas en las instalaciones de la Universidad Tecnológica de El Salvador (UTEC).

## Propósito
Facilitar un canal rápido y ordenado para que los usuarios reporten fallos técnicos (como problemas en proyectores, red o equipo de aula), asegurando que la información no se pierda ante cambios de orientación de pantalla ni al cerrar la aplicación.

## Funcionalidades principales
- **Registro de incidencias:** Formulario interactivo para ingresar título, descripción y nivel de prioridad (Alta, Media o Baja).
- **Validación básica:** Verifica que el campo de título no esté vacío antes de permitir el guardado y muestra retroalimentación en pantalla.
- **Manejo de estado con ViewModel:** Conserva los datos ingresados ante cambios de configuración (como la rotación de pantalla) mediante `IncidenciaViewModel`.
- **Persistencia local con Room (SQLite):** Almacena las incidencias en una base de datos local (`incidencias_db`) de forma asíncrona usando corrutinas (`viewModelScope.launch`).
- **Listado reactivo:** Recupera y muestra automáticamente las incidencias guardadas ordenadas por ID descendente mediante `Flow` y `collectAsState`, manteniendo los registros disponibles tras cerrar y reabrir la app.
- **Monitoreo de ciclo de vida y sensores:** Registro de eventos del ciclo de vida en Logcat e integración base del sensor acelerómetro.

## Tecnologías y arquitectura
- **Lenguaje:** Kotlin
- **Interfaz de usuario:** Jetpack Compose + Material 3
- **Arquitectura:** Separación de capas UI (`MainActivity`) → Estado (`IncidenciaViewModel`) → Persistencia (`IncidenciaDao` / `AppDatabase` con Room 2.x y KSP)
- **Asincronía:** Corrutinas de Kotlin y `Flow`

## Estructura principal del proyecto
- `MainActivity.kt`: Interfaz gráfica en Compose, manejo del formulario, visualización de la lista de incidencias y lectura del sensor.
- `IncidenciaViewModel.kt`: Gestión del estado de la pantalla, validaciones y comunicación con el DAO mediante corrutinas.
- `IncidenciaDatabase.kt`: Definición de la entidad `Incidencia`, el acceso a datos `IncidenciaDao` y la instancia única de `AppDatabase`.

## Instrucciones de ejecución
1. Clona este repositorio:
   ```bash
   git clone <https://github.com/JennOrellana/registro-incidencias-tpis1>