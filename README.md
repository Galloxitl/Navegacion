# Proyecto: Navegation

## Equipo
**Nombre del equipo:** LC 
**Integrantes:**
- Eric Lopez Arciniega
- Jaime Morales Gallo

## Descripción General
Este proyecto consiste en el desarrollo de un prototipo funcional de una aplicación Android que implementa **Jetpack Navigation Component** para gestionar la navegación entre múltiples pantallas.  

La aplicación incluye:
- Un **Menú Principal** con logotipo, nombre del equipo y botones para acceder al perfil de cada integrante.  
- **Pantallas de Perfil Biográfico**, donde cada integrante cuenta con su propia vista con imagen, nombre completo y una breve descripción personal y profesional.  

El prototipo demuestra el uso de un `NavHostFragment` y un **Navigation Graph** para la navegación entre pantallas, incluyendo el manejo del botón **Back** para regresar correctamente.  

## Tecnologías
- Android Studio  
- Jetpack Navigation Component  
- Kotlin / Java (dependiendo del desarrollo del equipo)  

## Instrucciones de Ejecución
1. Clona este repositorio en tu computadora.
2. Abre la carpeta con Android Studio.
3. Selecciona un emulador de dispositivo movil android con versión de Android mayor a 14.
4. Corre la app.

# Proyecto: APIs

## Equipo
**Nombre del equipo:** LC 
**Integrantes:**
- Eric Lopez Arciniega
- Jaime Morales Gallo 

## Descripción General
Este proyecto es una extensión del prototipo desarrollado en la **Tarea 11**, incorporando ahora la funcionalidad de **consumo de datos desde APIs web públicas** mediante la librería **OkHTTP** y la implementación de un **estilo gráfico unificado** basado en el **Neubrutalismo (Neubrutalism)**.  

La aplicación mantiene las pantallas previas (menú principal y perfiles biográficos), agregando un nuevo **Fragment** titulado **“Dato Perturbador”**, el cual muestra información obtenida en tiempo real desde dos fuentes externas:

- **Texto:** http://monsterballgo.com/api/datoperturbador  
- **Imagen:** https://cataas.com/cat  

El contenido mostrado incluye un **cuadro de texto** para el dato perturbador y un **cuadro de imagen** (en formato cuadrado o retrato) para la fotografía del gato. Se asegura que la imagen descargada tenga un tamaño adecuado utilizando los parámetros disponibles en la API.

## Características Principales
- Implementación de consumo de APIs usando **OkHTTP**.  
- Uso de **Fragments** para gestionar la nueva pantalla de datos.  
- Aplicación de un **estilo gráfico Neubrutalista** en todas las pantallas (tipografía, colores, botones e ilustraciones).  
- Integración del **Navigation Component** para una navegación fluida entre las pantallas del proyecto.  

## Tecnologías Utilizadas
- Android Studio  
- Kotlin / Java  
- OkHTTP (para peticiones HTTP)  
- Jetpack Navigation Component  
- Diseño UI: Estilo **Neubrutalism**  
