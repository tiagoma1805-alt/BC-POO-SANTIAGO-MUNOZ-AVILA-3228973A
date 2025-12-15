package co.edu.sena.santiago.sem010203040506070809;

public class employee extends person {

    private String cargo;

    public employee(String id, String nombre, String cargo) {
        super(id, nombre);
        this.cargo = cargo;
    }

    public String getCargo() {
        return cargo;
    }

    @Override
    public String getTipo() {
        return "Empleado";
    }
}
