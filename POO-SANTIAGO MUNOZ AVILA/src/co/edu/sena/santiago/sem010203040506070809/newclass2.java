package co.edu.sena.santiago.sem010203040506070809;

public class newclass2 {

    private String nombre;
    private String tipoPlaga;
    private double costo;

    public newclass2(String nombre, String tipoPlaga, double costo) {
        this.nombre = nombre;
        this.tipoPlaga = tipoPlaga;
        this.costo = costo;
    }

    public String obtenerDetalle() {
        return nombre + " (Plaga: " + tipoPlaga + ") - $" + costo;
    }

    public double getCosto() {
        return costo;
    }

    public String getTipoPlaga() {
        return tipoPlaga;
    }
}
