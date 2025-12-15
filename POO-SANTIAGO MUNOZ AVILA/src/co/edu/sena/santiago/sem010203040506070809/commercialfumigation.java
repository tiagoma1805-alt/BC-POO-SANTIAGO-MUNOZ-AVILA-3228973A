package co.edu.sena.santiago.sem010203040506070809;

public class commercialfumigation extends service {

    public commercialfumigation(String codigo, int area, double precioBase) {
        super(codigo, area, precioBase);
    }

    @Override
    public double calcularCosto() {
        return precioBase + (area * 800);
    }

    @Override
    public String getTipoServicio() {
        return "";
    }
}
