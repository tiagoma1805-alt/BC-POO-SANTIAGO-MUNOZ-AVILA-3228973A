package co.edu.sena.santiago.sem010203040506070809;

public class industrialfumigation extends fumigationservice
        implements Programable, Certificable {

    public industrialfumigation(String cliente, double precioBase, int areaMetros) {
        super(cliente, (int) precioBase, areaMetros);
    }

    @Override
    public double calcularCostoTotal() {
        double precioBase = 0;
        double areaMetros = 0;
        return precioBase + (areaMetros * 3500);
    }

    @Override
    public void programarServicio(String fecha) {
        System.out.println("Servicio industrial programado para: " + fecha);
    }

    @Override
    public String generarCertificado() {
        String cliente = "";
        return "Certificado de fumigación industrial para " + cliente;
    }
}
