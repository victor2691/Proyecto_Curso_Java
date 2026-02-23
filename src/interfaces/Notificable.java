package interfaces;

// Esta define un "contrato". Cualquier clase que la use debe saber cómo notificar.
public interface Notificable {
    void notificar(String mensaje);
}