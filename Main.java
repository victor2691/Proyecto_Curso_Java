import modelos.*;
import logica.ComunidadGestor;
import excepciones.EntidadNoEncontradaException;
import excepciones.CupoLlenoException; 

public class Main {
    public static void main(String[] args) {
        ComunidadGestor gestor = new ComunidadGestor();

        // 1. Creamos Personas
        Miembro m1 = new Miembro(1, "Juan Perez", 20);
        Miembro m2 = new Miembro(2, "Ana Lopez", 22);
        gestor.agregarPersona(m1);
        gestor.agregarPersona(m2);

        // 2. Creamos una Actividad con CUPO LIMITADO (1 persona)
        // ID: 101, Nombre: Taller de Java, Fecha: 2024-06-01, Cupo: 1
        Actividad tallerJava = new Actividad(101, "Taller de Java", "2024-06-01", 1);
        gestor.crearActividad(tallerJava);

        System.out.println("\n--- Probando Registro de Asistencias ---");

        try {
            // Intento 1: Juan se registra (Debe funcionar)
            gestor.registrarAsistencia(1, 101);

            // Intento 2: Juan intenta registrarse OTRA VEZ
            // (Debe decir que ya está registrado gracias al HashSet)
            gestor.registrarAsistencia(1, 101);

            // Intento 3: Ana intenta entrar (Debe lanzar CupoLlenoException)
            System.out.println("\nAna intenta inscribirse...");
            gestor.registrarAsistencia(2, 101);

        } catch (CupoLlenoException e) {
            System.out.println("ALERTA DE SISTEMA: " + e.getMessage());
        } catch (EntidadNoEncontradaException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        // 3. Ver estado final de la actividad
        System.out.println("\n--- Estado Final ---");
        System.out.println(tallerJava.toString());
        // 1. Mostrar lista ordenada
gestor.listarPersonasOrdenadas();

// 2. Buscar a alguien
gestor.buscarPorNombreParcial("ana");

// 3. Ver quién es el más activo
gestor.reporteTopAsistencias();

// 4. Ver qué actividad se llenó más
gestor.reporteMayorOcupacion();
    }
}