# Gestor de Comunidad (Victor IA) 🚀

Sistema de consola desarrollado en **Java** para la gestión integral de miembros, líderes y actividades de una comunidad. Aplica conceptos avanzados de Programación Orientada a Objetos (POO) y Estructuras de Datos.

## 🛠️ Tecnologías y Conceptos Aplicados
* **Lenguaje:** Java 17+
* **Estructuras:** HashMap, ArrayList, HashSet, TreeSet.
* **POO:** Herencia, Clases Abstractas, Interfaces, Encapsulamiento.
* **Flujos:** Java Streams para reportes y filtrado.

## 📊 Arquitectura del Sistema
```text
       <<Interface>>
        Notificable
             |
      [Persona (Abstract)]
      /                 \
 [Miembro]            [Lider]
    |                    |
    +-------+------------+
            |
      [ComunidadGestor] <---- [Actividad]
            |
      [Excepciones Personalizadas]