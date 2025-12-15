package co.edu.sena.santiago.sem010203040506070809;

public class class1 {

    private String documento;
    private String nombre;
    private String telefono;

    // Constructor completo
    public class1(String documento, String nombre, String telefono) {
        setDocumento(documento);
        setNombre(nombre);
        setTelefono(telefono);
    }

    // Constructor básico
    public class1(String documento, String nombre) {
        this(documento, nombre, "Sin teléfono");
    }

    // Constructor mínimo
    public class1(String documento) {
        this(documento, "Cliente sin nombre");
    }

    // Getters
    public String getDocumento() {
        return documento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    // Setters con validación
    public void setDocumento(String documento) {
        if (!validarTexto(documento)) {
            throw new IllegalArgumentException("Documento inválido");
        }
        this.documento = documento;
    }

    public void setNombre(String nombre) {
        if (!validarTexto(nombre)) {
            throw new IllegalArgumentException("Nombre inválido");
        }
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.length() < 7) {
            throw new IllegalArgumentException("Teléfono inválido");
        }
        this.telefono = telefono;
    }

    // Método privado auxiliar
    private boolean validarTexto(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }
}
