// Archivo: src/modelos/Persona.java
package modelos;

import interfaces.Notificable;

//Es "abstracta" porque no queremos crear una "Persona" genérica, sino Miembros o Líderes
public abstract class Persona implements Notificable {
    private int id;
    private String nombre;
    private int edad;

    public Persona(int id, String nombre, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }

    // Getters y Setters (Encapsulamiento)
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }

    @Override
    public String toString() {
        return String.format("[%d] %s (%d años)", id, nombre, edad);
    }
}