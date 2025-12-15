package co.edu.sena.santiago.sem010203040506070809;

public class subclass2 extends Tecnico {

    private int mesesContrato;

    public subclass2(String nombre, String identificacion,
                           double salarioBase, int mesesContrato) {
        super(nombre, identificacion, salarioBase);
        this.mesesContrato = mesesContrato;
    }

    @Override
    public Object calcularSalario() {
        Object salarioBase = null;
        return salarioBase;
    }
}
