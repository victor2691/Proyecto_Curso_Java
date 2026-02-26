// Archivo: src/modelos/Actividad.java
package modelos;

import java.util.HashSet;
import java.util.Set;

public class Actividad {
    private int id;
    private String nombre;
    private String fecha;
    private int cupoMaximo;
    // Guardamos solo los IDs de las personas que asistieron
    private Set<Integer> asistentesIds; // guarda el ID la referencia de la persona se una HashSet ya que no permite duplicados en una asistencia en el mismo ID de activadad

    public Actividad(int id, String nombre, String fecha, int cupoMaximo) {
        this.id = id;
        this.nombre = nombre;
        this.fecha = fecha;
        this.cupoMaximo = cupoMaximo;
        this.asistentesIds = new HashSet<>();
    }

    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getCupoMaximo() { return cupoMaximo; }
    public int getTotalAsistentes() { return asistentesIds.size(); }
    public Set<Integer> getAsistentesIds() { return asistentesIds; }

    @Override
    public String toString() {
        return String.format("Actividad: %s | Fecha: %s | Cupo: %d/%d", 
                nombre, fecha, asistentesIds.size(), cupoMaximo);
    }
}