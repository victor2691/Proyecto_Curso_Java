// Archivo: src/modelos/Lider.java
package modelos;

public class Lider extends Persona {
    private String departamento;

    public Lider(int id, String nombre, int edad, String departamento) {
        super(id, nombre, edad);
        this.departamento = departamento;
    }
    public String getDepartamento() {
    return departamento;
}

    @Override
    public void notificar(String mensaje) {
        System.out.println("Enviando Email Prioritario al Líder " + getNombre() + ": " + mensaje);
    }
    @Override
public String toString() {
    return super.toString() + " [Líder de " + departamento + "]";
}
}