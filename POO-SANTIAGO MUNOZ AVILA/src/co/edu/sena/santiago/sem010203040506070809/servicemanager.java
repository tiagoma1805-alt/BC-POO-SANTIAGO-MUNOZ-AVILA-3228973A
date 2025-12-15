package co.edu.sena.santiago.sem010203040506070809;

import java.util.ArrayList;
import java.util.List;

public class servicemanager {

    private List<service> servicios = new ArrayList<>();

    public void registrarServicio(service s) {
        servicios.add(s);
    }

    public int totalServicios() {
        return servicios.size();
    }

    public double totalFacturado() {
        double total = 0;
        for (service s : servicios) {
            total += s.calcularCosto();
        }
        return total;
    }
}
