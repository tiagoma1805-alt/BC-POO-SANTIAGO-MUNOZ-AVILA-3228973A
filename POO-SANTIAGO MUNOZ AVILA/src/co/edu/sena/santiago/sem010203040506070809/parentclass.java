package co.edu.sena.santiago.sem010203040506070809;

public class parentclass {

    protected String nombre;
    protected String identificacion;
    protected double salarioBase;

    public parentclass(String nombre, String identificacion, double salarioBase) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.salarioBase = salarioBase;
    }

    public double calcularSalario() {
        return salarioBase;
    }

    public String obtenerDescripcion() {
        return "Técnico: " + nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
