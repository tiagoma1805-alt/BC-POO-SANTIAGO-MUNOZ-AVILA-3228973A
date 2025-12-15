package co.edu.sena.santiago.sem010203040506070809;

public class main {

    public static void main(String[] args) {

        System.out.println("===== SISTEMA DE FUMIGACIÓN =====");

        // ===============================
        // SEMANA 1–4: Clases, constructores, herencia
        // ===============================
        ResidentialFumigation residencial = new ResidentialFumigation(
                "RES-001",
                120,
                80000
        );

        ResidentialFumigation comercial = new ResidentialFumigation(
                "COM-002",
                300,
                150000
        );

        // ===============================
        // SEMANA 5: Polimorfismo
        // ===============================
        System.out.println("\n--- SERVICIO RESIDENCIAL ---");
        residencial.mostrarInfo();
        System.out.println("Costo total: $" + residencial.calcularCosto());

        System.out.println("\n--- SERVICIO COMERCIAL ---");
        comercial.mostrarInfo();
        System.out.println("Costo total: $" + comercial.calcularCosto());

        // ===============================
        // SEMANA 6: Interfaces
        // ===============================
        residencial.programarServicio("2025-03-10");
        System.out.println(residencial.generarCertificado());

        // ===============================
        // SEMANA 7: Calificaciones
        // ===============================
        residencial.agregarCalificacion(5, "Excelente servicio");
        residencial.agregarCalificacion(4, "Muy bueno");

        System.out.println("Promedio calificaciones: "
                + residencial.obtenerPromedioCalificaciones());

        // ===============================
        // SEMANA 8–9: Colecciones y gestión
        // ===============================
        servicemanager manager = new servicemanager();
        manager.registrarServicio(residencial);
        manager.registrarServicio(comercial);

        System.out.println("\n--- ESTADÍSTICAS ---");
        System.out.println("Total servicios: " + manager.totalServicios());
        System.out.println("Total facturado: $" + manager.totalFacturado());
    }
}
