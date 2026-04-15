# Sistema de Gestion de Libreria

Proyecto academico realizado en Java Swing para administrar una libreria.

## Funcionalidades

- Registro de editoriales, generos, autores y libros
- Registro y anulacion de ventas
- Consulta de libros y ventas
- Persistencia del estado del sistema mediante serializacion

## Tecnologias

- Java
- Java Swing
- NetBeans / Ant

## Estado actual

Se ajusto la persistencia para evitar errores al guardar libros con imagenes en memoria y se centralizo la anulacion de ventas dentro del dominio.

## Como ejecutarlo

1. Abrir la carpeta `Codigo` en NetBeans.
2. Ejecutar la clase principal `Interfaz.MenuPrincipal`.
3. Si se desea usar datos previos, colocar `SistemaLibreria.ser` junto al ejecutable o en la carpeta desde la cual se corre la aplicacion.

## Que mostraria en portfolio

- Modelo de dominio orientado a objetos
- Aplicacion de escritorio con interfaz grafica
- Persistencia basica del estado
- Flujo completo de gestion de catalogo y ventas

## Siguientes mejoras recomendadas

- Agregar capturas de pantalla de la aplicacion
- Incorporar pruebas del dominio
- Separar mejor la logica de negocio de la interfaz
- Modernizar el sistema de persistencia
