import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Tarea {
    private String nombre;
    private int prioridad;

    public Tarea(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void ejecutar() {
        System.out.println("Nombre: " + nombre + ", Prioridad: " + prioridad);
    }
}

public class GestorDeTareas {
    private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Tarea> listaTareas = new ArrayList<>();
    private static final HashMap<String, Tarea> mapaTareas = new HashMap<>();
    private static int acumuladorPrioridades = 0;

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            try {
                opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1 -> agregarTarea();
                    case 2 -> listarTareas();
                    case 3 -> buscarTarea();
                    case 4 -> eliminarTarea();
                    case 5 -> mostrarAcumulador();
                    case 6 -> System.out.println("Saliendo del programa...");
                    default -> System.out.println("Opción inválida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingresa un número válido.");
                opcion = 0; }
        } while (opcion != 6);
    }

    private static void mostrarMenu() {
        System.out.println("=== Menú de Tareas ===");
        System.out.println("1. Agregar tarea");
        System.out.println("2. Listar tareas");
        System.out.println("3. Buscar tarea por ID");
        System.out.println("4. Eliminar tarea por ID");
        System.out.println("5. Ver total acumulado de prioridades");
        System.out.println("6. Salir");
        System.out.print("Elegí una opción: ");
    }

    private static void agregarTarea() {
        System.out.print("ID de la tarea: ");
        var id = sc.nextLine();

        if (mapaTareas.containsKey(id)) {
            System.out.println("Ya existe una tarea con ese ID.");
            return;
        }

        System.out.print("Nombre de la tarea: ");
        var nombre = sc.nextLine();

        System.out.print("Prioridad (1 a 5): ");
        int prioridad;
        try {
            prioridad = Integer.parseInt(sc.nextLine());
            if (prioridad < 1 || prioridad > 5) {
                System.out.println("Prioridad no válida.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Por favor, ingresa un número válido para la prioridad.");
            return;
        }

        var nueva = new Tarea(nombre, prioridad);
        listaTareas.add(nueva);
        mapaTareas.put(id, nueva);
        acumuladorPrioridades += prioridad;

        System.out.println("Tarea agregada con éxito.");
        System.out.println("Total acumulado de prioridades: " + acumuladorPrioridades);
    }

    private static void listarTareas() {
        if (mapaTareas.isEmpty()) {
            System.out.println("No hay tareas para mostrar.");
            return;
        }

        System.out.println("\n=== Tareas Registradas ===");
        mapaTareas.forEach((String id, Tarea tarea) -> {
            System.out.print("ID: " + id + " - ");
            int i = 1;
            tarea.ejecutar();
        });
    }

    private static void buscarTarea() {
        System.out.print("Ingresa el ID de la tarea a buscar: ");
        var id = sc.nextLine();

        var t = mapaTareas.get(id);
        if (t != null) {
            System.out.print("Tarea encontrada: ");
            t.ejecutar();
        } else {
            System.out.println("No se encontró ninguna tarea con ese ID.");
        }
    }

    private static void eliminarTarea() {
        System.out.print("Ingresa el ID de la tarea a eliminar: ");
        var id = sc.nextLine();

        if (mapaTareas.containsKey(id)) {
            var tarea = mapaTareas.get(id);
            mapaTareas.remove(id);
            listaTareas.remove(tarea);
            acumuladorPrioridades -= tarea.getPrioridad();
            System.out.println("Tarea eliminada con éxito.");
        } else {
            System.out.println("No se encontró ninguna tarea con ese ID.");
        }
    }

    private static void mostrarAcumulador() {
        System.out.println("Total acumulado de prioridades: " + acumuladorPrioridades);
    }
}
