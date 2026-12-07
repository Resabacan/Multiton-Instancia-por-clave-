# Flujo de trabajo asistido - Multiton TendaK

## Objetivo

Diseñar, implementar y validar en Java el patrón Multiton mediante configuraciones reutilizables del carrito inteligente TendaK 2WD, manteniendo una instancia por cada clave de configuración.

## Entradas

- Enunciado y criterios de aceptación de la actividad Multiton.
- Infografía de referencia adjunta a la actividad.
- Contexto del proyecto personal TendaK 2WD.
- Requisitos de entrega: código Java, README, flujo agéntico, diagramas SVG e infografía.

## Pasos realizados

1. **Análisis:** se identificó que el programa debe conservar una instancia por clave, reutilizarla ante solicitudes repetidas y crear objetos distintos para claves diferentes.
2. **Caso de uso:** se eligió administrar perfiles de configuración del carrito TendaK: `PRACTICA`, `NORMAL` y `DEMOSTRACION`.
3. **Diseño:** se definió una clase con constructor privado y un registro estático de instancias.
4. **Validación de claves:** se estableció la normalización de claves, el rechazo de claves nulas o vacías y una excepción explícita para claves desconocidas.
5. **Ciclo de vida:** se añadieron operaciones para liberar una instancia o limpiar todo el registro.
6. **Implementación:** se generaron las clases Java, el programa de demostración, el README y los diagramas UML.
7. **Validación técnica:** se compiló y ejecutó el programa, comprobando identidad de objetos con `==`, perfiles diferentes, clave desconocida y creación posterior a liberar una instancia.

## Agentes o herramientas utilizadas

- **Asistente de IA:** apoyo para analizar los criterios, proponer la estructura, elaborar código y documentación inicial.
- **JDK (`javac` y `java`):** compilación y ejecución del ejemplo.
- **Editor de texto / IDE:** revisión del código y los documentos.
- **Git y GitHub:** control de versiones y publicación del repositorio por el equipo.

## Archivos generados

- `src/mx/com/cuh/tendak/configuracion/ConfiguracionCarrito.java`
- `src/mx/com/cuh/tendak/excepciones/ClaveConfiguracionNoValidaException.java`
- `src/mx/com/cuh/tendak/app/Principal.java`
- `README.md`
- `docs/uml/diagrama_clases.svg`
- `docs/uml/diagrama_secuencia.svg`
- `docs/infografia_patron.png`
- `docs/flujo_agentico.md`

## Validación humana del flujo asistido

Antes de entregar, el equipo debe:

- Revisar que el constructor de `ConfiguracionCarrito` sea privado.
- Confirmar que dos solicitudes de la misma clave devuelvan la misma referencia (`==`).
- Confirmar que claves distintas devuelvan referencias diferentes.
- Probar claves nulas, vacías y desconocidas.
- Comprobar que liberar una clave permita crear una instancia nueva en una solicitud posterior.
- Abrir los dos diagramas SVG y comprobar que se encuentran en `docs/uml/`.
- Revisar la legibilidad y el contenido de la infografía.
- Compilar y ejecutar el proyecto en el equipo donde se realizará la entrega.

La IA apoyó la elaboración inicial; la revisión, comprensión, ejecución y aprobación final corresponden al equipo.
