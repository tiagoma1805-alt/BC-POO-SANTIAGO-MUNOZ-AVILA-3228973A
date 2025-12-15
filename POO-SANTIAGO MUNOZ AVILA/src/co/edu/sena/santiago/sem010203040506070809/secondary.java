package co.edu.sena.santiago.sem010203040506070809;

public class secondary {

    // Atributos
    private String documento;
    private String nombre;
    private String telefono;
    private int serviciosContratados;

    // Constructor
    public secondary(String documento, String nombre, String telefono) {
        this.documento = documento;
        this.nombre = nombre;
        this.telefono = telefono;
        this.serviciosContratados = 0;
    }

    // Métodos
    public void mostrarDatos() {
        System.out.println("Cliente: " + nombre);
        System.out.println("Documento: " + documento);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Servicios contratados: " + serviciosContratados);
    }

    public void contratarServicio() {
        serviciosContratados++;
    }

    public boolean esClienteFrecuente() {
        return serviciosContratados >= 2;
    }

    // Getter
    public String getNombre() {
        return nombre;
    }
}
