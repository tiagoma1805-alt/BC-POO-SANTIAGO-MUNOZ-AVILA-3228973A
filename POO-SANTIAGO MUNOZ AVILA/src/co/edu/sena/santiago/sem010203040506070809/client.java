package co.edu.sena.santiago.sem010203040506070809;

public class client extends person {

    private String telefono;

    public client(String id, String nombre) {
        super(id, nombre);
        if (telefono == null || telefono.isBlank()) {
            throw new IllegalArgumentException("Teléfono inválido");
        }
        this.telefono = telefono;
    }

    public String getTelefono() {
        return telefono;
    }

    @Override
    public String getTipo() {
        return "Cliente";
    }

    @Override
    public String toString() {
        return nombre + " (" + telefono + ")";
    }
}
