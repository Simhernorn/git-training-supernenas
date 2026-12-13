

import java.util.Scanner;

public class Miembros {

    private Scanner scanner;

    public Miembros() {
        scanner = new Scanner(System.in);
    }

    public void mostrarMiembros() {

        int opcion;

        do {
            System.out.println("\n==============================");
            System.out.println("       MIEMBROS DEL EQUIPO");
            System.out.println("==============================");
            System.out.println("1. Antuan");
            System.out.println("2. Hugo");
            System.out.println("3. Samu");
            System.out.println("4. Joan");
            System.out.println("0. Volver al menu principal");
            System.out.println("==============================");
            System.out.print("Seleccione un miembro: ");

            opcion = scanner.nextInt();

            switch (opcion) {

                case 1:
                    mostrarAntuan();
                    break;

                case 2:
                    mostrarHugo();
                    break;

                case 3:
                    mostrarSamu();
                    break;

                case 4:
                    mostrarJoan();
                    break;

                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 0);
    }

    private void mostrarAntuan() {
        System.out.println("\n========== ANTuan ==========");
        System.out.println("Nombre: Antuan");
        System.out.println("Cargo: Scrum Master");
        System.out.println("Trabajo:");
        System.out.println("- Organizar y coordinar el equipo.");
        System.out.println("- Gestionar las reuniones Scrum.");
        System.out.println("- Supervisar el desarrollo del proyecto.");
        System.out.println("- Eliminar impedimentos del equipo.");
        System.out.println("- Asegurar el cumplimiento de los objetivos.");
    }

    private void mostrarHugo() {
        System.out.println("\n========== HUGO ==========");
        System.out.println("Nombre: Hugo");
        System.out.println("Cargo: Encargado de Marketing y Desarrollador Full-Stack");
        System.out.println("Trabajo:");
        System.out.println("- Gestionar las estrategias de marketing.");
        System.out.println("- Desarrollar funcionalidades Front-End.");
        System.out.println("- Desarrollar funcionalidades Back-End.");
        System.out.println("- Integrar las diferentes partes de la aplicacion.");
        System.out.println("- Colaborar en el desarrollo del proyecto.");
    }

    private void mostrarSamu() {
        System.out.println("\n========== SAMU ==========");
        System.out.println("Nombre: Samu");
        System.out.println("Cargo: Desarrollador Back-End");
        System.out.println("Trabajo:");
        System.out.println("- Desarrollar la logica del servidor.");
        System.out.println("- Gestionar la conexion con la base de datos.");
        System.out.println("- Crear y mantener servicios y funcionalidades.");
        System.out.println("- Implementar la logica de negocio.");
        System.out.println("- Colaborar en la integracion del sistema.");
    }

    private void mostrarJoan() {
        System.out.println("\n========== JOAN ==========");
        System.out.println("Nombre: Joan");
        System.out.println("Cargo: Desarrollador Back-End");
        System.out.println("Trabajo:");
        System.out.println("- Desarrollar funcionalidades del servidor.");
        System.out.println("- Implementar la logica de la aplicacion.");
        System.out.println("- Gestionar operaciones con la base de datos.");
        System.out.println("- Revisar y corregir errores.");
        System.out.println("- Colaborar en el mantenimiento del sistema.");
    }
}
