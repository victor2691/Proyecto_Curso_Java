

# Decisiones de Diseño y Reglas de Negocio

Se decidió modelar Lider como una subclase directa de Persona en lugar de heredar de Miembro para mantener simplicidad académica y cumplir estrictamente con los requerimientos del enunciado. En un sistema real, Lider podría modelarse como un rol o especialización de Miembro.

Este documento detalla la lógica aplicada en el desarrollo del Gestor de Comunidad.

## 1. Reglas de Negocio
* **Unicidad de Identidad:** Cada persona tiene un `ID` único gestionado mediante un `HashMap`. No se permiten registros duplicados con el mismo identificador.
* **Control de Asistencia:** Una persona solo puede registrarse **una vez** en la misma actividad. Se utilizó un `HashSet<Integer>` interno en la clase `Actividad` para validar esto de forma eficiente.
* **Elegibilidad de Liderazgo:** Para que un `Miembro` sea considerado apto para el rol de `Lider`, se ha establecido una validación de edad mínima (18 años) en la clase gestora.
* **Gestión de Cupos:** El sistema lanza una excepción personalizada `CupoLlenoException` si se intenta registrar a alguien en una actividad que ha alcanzado su límite de capacidad.

## 2. Justificación de Colecciones
* **HashMap<Integer, Persona>:** Elegido para el almacenamiento principal de personas por su alta eficiencia en búsquedas directas por ID ($O(1)$).
* **ArrayList<Actividad>:** Utilizado para las actividades ya que permite un acceso secuencial y dinámico para generar reportes globales.
* **TreeSet:** Implementado en el reporte de listado alfabético para garantizar que los nombres se presenten ordenados sin necesidad de reordenar la lista manualmente.

## 3. Manejo de Errores
Se implementaron excepciones personalizadas que heredan de `Exception` para separar los errores de lógica de negocio (como el cupo lleno) de los errores técnicos del sistema, mejorando la legibilidad y mantenimiento del código.