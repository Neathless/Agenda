import java.util.ArrayList;
import java.util.List;

public class Agenda {
    private List<Tarea> tareas;

    public Agenda() {
        this.tareas = new ArrayList<>();
    }

    public void añadirTarea(String descripcion) {
        tareas.add(new Tarea(descripcion));
    }

    public void marcarCompletada(int indice) {
        if (indice >= 0 && indice < tareas.size()) {
            tareas.get(indice).marcarComoCompletada();
        } else {
            System.out.println("Índice no válido.");
        }
    }

    // NUEVO MÉTODO PARA ELIMINAR (Paso 4 del menú)
    public void eliminarTarea(int indice) {
        if (indice >= 0 && indice < tareas.size()) {
            tareas.remove(indice);
            System.out.println("Tarea eliminada correctamente.");
        } else {
            System.out.println("Error: Índice fuera de rango.");
        }
    }

    public void listarTareas() {
        if (tareas.isEmpty()) {
            System.out.println("La agenda está vacía.");
        } else {
            for (int i = 0; i < tareas.size(); i++) {
                System.out.println(i + ". " + tareas.get(i));
            }
        }
    }

    public List<Tarea> getTareas() {
        return tareas;
    }
}