public class Estadisticas {

    private String[] miembros = {"Antuan", "Hugo", "Samu", "Joan"};

    private String[] roles = {
        "Scrum Master",
        "Encargado de Marketing y Desarrollador Full-Stack",
        "Desarrollador Back-End",
        "Desarrollador Back-End"
    };

    private String[] tecnologias = {"Java", "Kotlin", "SQL", "Git y GitHub"};

    public Estadisticas() {
    }

    public void mostrarEstadisticas() {
        System.out.println("\n==============================");
        System.out.println("    ESTADISTICAS DEL EQUIPO");
        System.out.println("==============================");
        System.out.println("Numero de miembros: " + miembros.length);
        System.out.println("Numero de tecnologias: " + tecnologias.length);
        System.out.println("\nMiembros por rol:");
        mostrarMiembrosPorRol();
    }

    private void mostrarMiembrosPorRol() {
        for (int i = 0; i < roles.length; i++) {
            if (esPrimeraVez(roles[i], i)) {
                System.out.println("- " + roles[i] + ": " + contarRol(roles[i]));
            }
        }
    }

    private boolean esPrimeraVez(String rol, int posicion) {
        for (int i = 0; i < posicion; i++) {
            if (roles[i].equals(rol)) {
                return false;
            }
        }
        return true;
    }

    private int contarRol(String rol) {
        int total = 0;
        for (String r : roles) {
            if (r.equals(rol)) {
                total++;
            }
        }
        return total;
    }
}
