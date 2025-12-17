package unitutor.util;

public class ServerChecker {

    public static void checkServer() {
        
    }

    private static void printSolution() {
        System.out.println("\nâ”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”");
        System.out.println(" Inicia el servidor BackendServer");
        System.out.println("â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”");
        System.out.println("");
        System.out.println("OPCIÃ“N 1 - Ejecutar execute.bat (Windows):");
        System.out.println("  1. Abre terminal en el directorio raÃ­z");
        System.out.println("  2. Ejecuta: execute.bat");
        System.out.println("");
        System.out.println("OPCIÃ“N 2 - Ejecutar manualmente:");
        System.out.println("  Terminal 1:");
        System.out.println("    cd c:\\...grupo2_unitutor_app");
        System.out.println("    javac BackendServer.java");
        System.out.println("    java BackendServer");
        System.out.println("");
        System.out.println("  Terminal 2 (espera 3 segundos):");
        System.out.println("    cd unitutor_Grupo2");
        System.out.println("    java -cp bin unitutor.Main");
        System.out.println("");
        System.out.println("â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”â”");
    }

    private static void printAvailableEndpoints() {
        System.out.println("\nEndpoints disponibles:");
        System.out.println("   GET  /api/health");
        System.out.println("   GET  /api/estudiantes");
        System.out.println("   GET  /api/tutores");
        System.out.println("   GET  /api/materias");
        System.out.println("   GET  /api/disponibilidad?tutorId={id}");
        System.out.println("   GET  /api/tutorias");
        System.out.println("   GET  /api/feedback");
    }
}

