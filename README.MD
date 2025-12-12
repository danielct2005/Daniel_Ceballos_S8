# SalmonttApp - Sistema de Gestión v2.0 🐟

## Descripción
Actualización del sistema de gestión para la empresa Salmontt. Esta versión incorpora una arquitectura orientada a objetos avanzada, permitiendo la gestión unificada de Centros de Cultivo y Empleados mediante interfaces y polimorfismo. Incluye interfaz gráfica basada en Swing (JOptionPane).

## Integrantes
* Daniel Ceballos Troncoso

## Características Técnicas
* **Interfaz `Registrable`:** Define el comportamiento común para mostrar resúmenes.
* **Herencia:** Clase base abstracta `Entidad` extendida por `CentroCultivo` y `Empleado`.
* **Polimorfismo:** Uso de `ArrayList<Registrable>` para manejar distintos tipos de objetos en una sola colección.
* **Validación de Tipos:** Uso de `instanceof` para aplicar lógica específica según la clase (ej. bonos para empleados).
* **Interfaz Gráfica:** Menús interactivos con `JOptionPane`.

## Cómo Ejecutar
1. Clonar el repositorio.
2. Abrir en IntelliJ IDEA.
3. Navegar a `src/cl/salmontt/ui/SalmonttAppGUI.java`.
4. Ejecutar el método `main`.