public class AgendaTest {
    public static void runTests() {
        System.out.println("Ejecutando auto-diagnóstico...");
        Agenda agenda = new Agenda();
        
        // Test de añadir
        agenda.añadirTarea("Test");
        boolean añadida = agenda.getTareas().size() == 1;
        
        // Test de eliminar
        agenda.eliminarTarea(0);
        boolean eliminada = agenda.getTareas().isEmpty();

        if (añadida && eliminada) {
            System.out.println(">>> PRUEBAS SUPERADAS EXITOSAMENTE.");
        } else {
            System.out.println(">>> ERROR EN LAS PRUEBAS.");
            System.exit(1); // Importante para que GitHub Actions detecte el fallo
        }
    }

    public static void main(String[] args) {
        runTests();
    }
}