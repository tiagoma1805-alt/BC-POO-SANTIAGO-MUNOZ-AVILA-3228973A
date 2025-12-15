package co.edu.sena.santiago.sem010203040506070809;

public class major {

    // Atributos
    private String codigoServicio;
    private String tipoPlaga;
    private double precioBase;
    private int areaMetros;
    private boolean certificadoIncluido;

    // Constructor
    public major(String codigoServicio, String tipoPlaga,
                              double precioBase, int areaMetros) {
        this.codigoServicio = codigoServicio;
        this.tipoPlaga = tipoPlaga;
        this.precioBase = precioBase;
        this.areaMetros = areaMetros;
        this.certificadoIncluido = true;
    }

    // Método void
    public void mostrarInformacion() {
        System.out.println("=== SERVICIO DE FUMIGACIÓN ===");
        System.out.println("Código: " + codigoServicio);
        System.out.println("Plaga: " + tipoPlaga);
        System.out.println("Área: " + areaMetros + " m2");
        System.out.println("Certificado: " + (certificadoIncluido ? "Sí" : "No"));
    }

    // Método con valor calculado
    public double calcularCostoTotal() {
        return precioBase * areaMetros;
    }

    // Getter
    public String getTipoPlaga() {
        return tipoPlaga;
    }

    // Setter
    public void setCertificadoIncluido(boolean certificadoIncluido) {
        this.certificadoIncluido = certificadoIncluido;
    }
}
