import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Agenda miAgenda = new Agenda();
        Scanner sn = new Scanner(System.in);
        boolean salir = false;

        // Variable de entorno para el log (Paso 4 y 5 del PDF)
        String estudiante = System.getenv("STUDENT_NAME");
        if (estudiante == null) estudiante = "Estudiante UV";

        while (!salir) {
            System.out.println("\n=====");
            System.out.println("ORGANIZADOR DE TAREAS");
            System.out.println("[Usuario: " + estudiante + "]");
            System.out.println("1. Agregar una nueva tarea");
            System.out.println("2. Listar todas las tareas");
            System.out.println("3. Marcar tarea como completada");
            System.out.println("4. Eliminar una tarea"); // Requisito 
            System.out.println("5. Ejecutar auto-diagnóstico (Tests)");
            System.out.println("6. Salir");
            
            System.out.print("Seleccione una opción: ");
            int opcion = sn.nextInt();
            sn.nextLine(); 

            switch (opcion) {
                case 1:
                    System.out.print("Descripción de la tarea: ");
                    miAgenda.añadirTarea(sn.nextLine());
                    break;
                case 2:
                    miAgenda.listarTareas();
                    break;
                case 3:
                    System.out.print("Número de tarea a completar: ");
                    miAgenda.marcarCompletada(sn.nextInt());
                    break;
                case 4:
                    // IMPLEMENTACIÓN DE ELIMINAR
                    System.out.print("Número de tarea a eliminar: ");
                    int idEliminar = sn.nextInt();
                    miAgenda.eliminarTarea(idEliminar);
                    break;
                case 5:
                    AgendaTest.runTests();
                    break;
                case 6:
                    salir = true;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}