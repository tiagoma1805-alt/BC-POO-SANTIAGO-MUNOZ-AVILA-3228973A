package co.edu.sena.santiago.sem010203040506070809;

import java.util.ArrayList;

public class managerclass {

    private String nombre;
    private ArrayList<ServicioProgramado> servicios;

    public managerclass(String nombre) {
        this.nombre = nombre;
        this.servicios = new ArrayList<>();
    }

    public void agregarServicio(ServicioProgramado servicio) {
        servicios.add(servicio);
    }

    public void mostrarServicios() {
        System.out.println("=== SERVICIOS PROGRAMADOS ===");
        for (ServicioProgramado s : servicios) {
            System.out.println(s.obtenerResumen());
        }
    }

    public int contarServicios() {
        return servicios.size();
    }
}
