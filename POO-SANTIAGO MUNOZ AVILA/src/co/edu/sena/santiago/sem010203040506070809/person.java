package co.edu.sena.santiago.sem010203040506070809;

public abstract class person {

    protected String id;
    protected String nombre;

    public person(String id, String nombre) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID inválido");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre inválido");
        }
        this.id = id;
        this.nombre = nombre;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract String getTipo();
}
