package co.edu.sena.santiago.sem010203040506070809;

import java.util.ArrayList;

public class sistemafumigacion {

    private ArrayList<Tecnico> tecnicos;

    public sistemafumigacion() {
        tecnicos = new ArrayList<>();
    }

    // Método polimórfico
    public void agregarTecnico(Tecnico tecnico) {
        tecnicos.add(tecnico);
        System.out.println("Técnico agregado: " + tecnico.obtenerDescripcion());
    }

    // Polimorfismo dinámico
    public void procesarPago(Tecnico tecnico) {
        System.out.println("Procesando pago para: " + tecnico.getNombre());
        System.out.println("Salario: $" + tecnico.calcularSalario());
    }

    // Procesa todos
    public void procesarNominaCompleta() {
        System.out.println("\n=== NÓMINA DE FUMIGACIÓN ===");
        double total = 0;

        for (Tecnico t : tecnicos) {
            procesarPago(t); // Dynamic binding
            total += Double.parseDouble((String) t.calcularSalario());
            System.out.println("---");
        }
        System.out.println("TOTAL A PAGAR: $" + total);
    }

    public void generarReporte() {
        System.out.println("\n=== REPORTE DE TÉCNICOS ===");
        for (Tecnico t : tecnicos) {
            System.out.println(t.obtenerDescripcion());
            System.out.println("Salario: $" + t.calcularSalario());
        }
    }
}
