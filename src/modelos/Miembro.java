package modelos;

public class Miembro extends Persona {
    private int asistenciasContador = 0;

    public Miembro(int id, String nombre, int edad) {
        super(id, nombre, edad);
    }

    public void incrementarAsistencia() { this.asistenciasContador++; }
    public int getAsistenciasContador() { return asistenciasContador; }

    @Override
    public void notificar(String mensaje) {
        System.out.println("Enviando SMS a Miembro " + getNombre() + ": " + mensaje);
    }
}