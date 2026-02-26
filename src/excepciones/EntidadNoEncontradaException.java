// buscamos a alguien que no existe
package excepciones;

public class EntidadNoEncontradaException extends Exception {
    public EntidadNoEncontradaException(String mensaje) {
        super(mensaje); //invoca al constructor de la superclase (la clase padre).
    }
}