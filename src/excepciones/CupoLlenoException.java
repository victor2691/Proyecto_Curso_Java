package excepciones;

public class CupoLlenoException extends Exception {
    public CupoLlenoException(String mensaje) {
        super(mensaje); //invoca al constructor de la superclase (la clase padre).
    }
}
