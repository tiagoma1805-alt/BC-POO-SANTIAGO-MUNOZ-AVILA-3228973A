package co.edu.sena.santiago.sem010203040506070809;

import java.util.ArrayList;
import java.util.List;

public class ResidentialFumigation extends service
        implements Programable, Certificable, Calificable {

    private List<Integer> calificaciones = new ArrayList<>();

    public ResidentialFumigation(String codigo, int area, double precioBase) {
        super(codigo, area, precioBase); // 🔥 AQUÍ ESTÁ LA CLAVE
    }

    @Override
    public double calcularCosto() {
        return precioBase + (area * 500);
    }

    @Override
    public double calcularCostoTotal() {
        return 0;
    }

    @Override
    public void programarServicio(String fecha) {
        System.out.println("Servicio residencial programado para: " + fecha);
    }

    @Override
    public String generarCertificado() {
        return "Certificado generado para el servicio " + codigo;
    }

    @Override
    public String getTipoServicio() {
        return "";
    }

    @Override
    public void agregarCalificacion(int estrellas, String comentario) {
        calificaciones.add(estrellas);
        System.out.println("Comentario: " + comentario);
    }

    @Override
    public double obtenerPromedioCalificaciones() {
        int suma = 0;
        for (int c : calificaciones) {
            suma += c;
        }
        return calificaciones.isEmpty() ? 0 : (double) suma / calificaciones.size();
    }
}
