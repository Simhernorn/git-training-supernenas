

import java.util.Scanner;

public class Menu {

    private Scanner scanner = new Scanner(System.in);

    public void mostrarMenu() {

        int opcion;

        do {
            System.out.println("\n======================");
            System.out.println("    MENU PRINCIPAL");
            System.out.println("======================");
            System.out.println();
            System.out.println("Equipo: Supernenas");
            System.out.println();
            System.out.println("1. Ver miembros");
            System.out.println("2. Ver tecnologias");
            System.out.println("3. Ver informacion del proyecto");
            System.out.println("4. Ver informacion del equipo");
            System.out.println("5. Ver estadisticas del equipo");
            System.out.println("0. Salir");

            System.out.print("\nSeleccione una opcion: ");

            opcion = leerOpcion();

            switch (opcion) {

                case 1:
                    Miembros miembros = new Miembros();
                    miembros.mostrarMiembros();
                    break;

                case 2:
                    Tecnologias tecnologias = new Tecnologias();
                    tecnologias.mostrarTecnologias();
                    break;

                case 3:
                    Info info = new Info();
                    info.mostrarInfo();
                    break;

                case 4:
                    Info infoREADME = new Info();
                    infoREADME.mostrarREADME();
                    break;

                case 5:
                    Estadisticas estadisticas = new Estadisticas();
                    estadisticas.mostrarEstadisticas();
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion invalida. Seleccione una opcion valida.");
            }

        } while (opcion != 0);

        scanner.close();
    }

    // Lee la opcion del menu. Si no es un numero, avisa y devuelve -1
    // para que se trate como opcion invalida en lugar de cerrar el programa.
    private int leerOpcion() {
        if (scanner.hasNextInt()) {
            return scanner.nextInt();
        }

        scanner.next(); // descarta la entrada no numerica
        System.out.println("Debe introducir un numero.");
        return -1;
    }
}
