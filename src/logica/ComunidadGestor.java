package logica;

import modelos.*;
import excepciones.CupoLlenoException;
import excepciones.EntidadNoEncontradaException;
import java.util.*;
import java.util.stream.Collectors;

public class ComunidadGestor {
    // HashMap:Llave - Valor La clave es el ID (Integer) y el valor es el objeto Persona.
    // Es perfecto porque no permite IDs duplicados y la búsqueda es ultra rápida.
    //Solo le indico que la llave va a ser un entero y le indico la clase
    private Map<Integer, Persona> personas;

    // HashSet:Guarda elementos únicos.  No hay llaves, solo el objeto en sí.
    //  Para guardar roles (Líder, Miembro, Voluntario).
    // El Set no permite elementos repetidos, ideal para esta restricción del
    // proyecto.
    private Set<String> rolesExistentes;

    public ComunidadGestor() {
        this.personas = new HashMap<>();
        this.rolesExistentes = new HashSet<>();

        // Inicializamos algunos roles básicos
        rolesExistentes.add("Lider");
        rolesExistentes.add("Miembro");
    }

    // --- CRUD DE PERSONAS ---

    // CREAR: Agregamos una persona al Map
    public void agregarPersona(Persona p) {
        if (personas.containsKey(p.getId())) {
            System.out.println("Error: Ya existe una persona con el ID " + p.getId());
        } else {
            personas.put(p.getId(), p);
            System.out.println("Persona agregada: " + p.getNombre());
        }
    }

    // LEER: Buscar por ID
    public Persona buscarPersona(int id) throws EntidadNoEncontradaException {
        if (!personas.containsKey(id)) {
            // Si no está, lanzamos nuestra excepción propia
            throw new EntidadNoEncontradaException("La persona con ID " + id + " no existe.");
        }
        return personas.get(id);
    }

    // ELIMINAR
    public void eliminarPersona(int id) throws EntidadNoEncontradaException {
        if (!personas.containsKey(id)) {
            throw new EntidadNoEncontradaException("No se puede eliminar: ID no encontrado.");
        }
        personas.remove(id);
        System.out.println("Persona con ID " + id + " eliminada.");
    }

    // LISTAR: Convertimos los valores del Map en una lista para mostrarlos
    public void listarPersonas() {
        if (personas.isEmpty()) {
            System.out.println("La comunidad está vacía.");
            return;
        }
        System.out.println("\n--- Lista de Miembros y Líderes ---");
        for (Persona p : personas.values()) {
            System.out.println(p); // Usa el toString() que definimos antes
        }
    }

    // EXTRA: Regla de Elegibilidad (Dificultad extra)
    // Para ser Líder debe ser mayor de 18 años.
    public boolean esElegibleParaLider(Miembro m) {
        return m.getEdad() >= 18;
    }

    // Importa esto arriba:
    // import excepciones.CupoLlenoException;

    private List<Actividad> listaActividades = new ArrayList<>();

    // --- CRUD ACTIVIDADES ---
    public void crearActividad(Actividad a) {
        listaActividades.add(a);
        System.out.println("Actividad creada: " + a.getNombre());
    }

    // --- LÓGICA DE ASISTENCIA ---
    public void registrarAsistencia(int personaId, int actividadId)
            throws EntidadNoEncontradaException, CupoLlenoException {

        // 1. Validar que la persona existe
        if (!personas.containsKey(personaId)) {
            throw new EntidadNoEncontradaException("Persona no encontrada para asistencia.");
        }

        // 2. Buscar la actividad (usamos un Stream para buscar rápido en la lista)
        Actividad actividad = listaActividades.stream()
                .filter(a -> a.getId() == actividadId)
                .findFirst()
                .orElseThrow(() -> new EntidadNoEncontradaException("Actividad no encontrada."));

        // 3. Validar cupo
        if (actividad.getTotalAsistentes() >= actividad.getCupoMaximo()) {
            throw new CupoLlenoException("¡Lo sentimos! El cupo para '" + actividad.getNombre() + "' está lleno.");
        }

        // 4. Registrar (El HashSet se encarga de no duplicar si ya estaba)
        boolean nuevo = actividad.getAsistentesIds().add(personaId);

        if (nuevo) {
            System.out.println("Asistencia registrada: " + personas.get(personaId).getNombre() +
                    " en " + actividad.getNombre());

            // Si es Miembro, le sumamos a su contador personal para el reporte final
            Persona p = personas.get(personaId);
            if (p instanceof Miembro) {
                ((Miembro) p).incrementarAsistencia();
            }
        } else {
            System.out.println("Aviso: La persona ya estaba registrada en esta actividad.");
        }
    }
    // --- SECCIÓN DE REPORTES ---

    // 1. Listado ordenado por nombre usando TreeSet
    public void listarPersonasOrdenadas() {
        System.out.println("\n--- Comunidad Ordenada por Nombre (TreeSet) ---");
        // El TreeSet ordena automáticamente si le pasamos un Comparator
        Set<Persona> ordenadas = new TreeSet<>(Comparator.comparing(Persona::getNombre));
        ordenadas.addAll(personas.values());

        ordenadas.forEach(System.out::println);
    }

    // 2. Actividad con mayor ocupación (%)
    public void reporteMayorOcupacion() {
        if (listaActividades.isEmpty())
            return;

        Actividad mayor = listaActividades.stream()
                .max(Comparator.comparingDouble(a -> (double) a.getTotalAsistentes() / a.getCupoMaximo()))
                .orElse(null);

        if (mayor != null) {
            double porcentaje = ((double) mayor.getTotalAsistentes() / mayor.getCupoMaximo()) * 100;
            System.out.println("\n--- Actividad Más Exitosa ---");
            System.out.printf("La actividad '%s' tiene un %.2f%% de ocupación.\n",
                    mayor.getNombre(), porcentaje);
        }
    }

    // 3. Top 5 Personas con más asistencias
    public void reporteTopAsistencias() {
        System.out.println("\n--- TOP 5 ASISTENCIAS (Solo Miembros) ---");

        personas.values().stream()
                .filter(p -> p instanceof Miembro) // Solo nos interesan miembros
                .map(p -> (Miembro) p)
                .sorted(Comparator.comparingInt(Miembro::getAsistenciasContador).reversed()) // De mayor a menor
                .limit(5) // Solo los primeros 5
                .forEach(m -> System.out.println(m.getNombre() + ": " + m.getAsistenciasContador() + " asistencias"));
    }

    public void buscarPorNombreParcial(String texto) {
        System.out.println("\n--- Resultados de búsqueda para: '" + texto + "' ---");
        List<Persona> resultados = personas.values().stream()
                .filter(p -> p.getNombre().toLowerCase().contains(texto.toLowerCase()))
                .collect(Collectors.toList());

        if (resultados.isEmpty()) {
            System.out.println("No se encontraron coincidencias.");
        } else {
            resultados.forEach(System.out::println);
        }
    }
}