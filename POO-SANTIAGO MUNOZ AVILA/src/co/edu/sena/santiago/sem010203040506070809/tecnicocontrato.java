package co.edu.sena.santiago.sem010203040506070809;

public class tecnicocontrato extends Tecnico {

    private int mesesContrato;

    public tecnicocontrato(String nombre, String identificacion,
                           double salarioBase, int mesesContrato) {
        super(nombre, identificacion, salarioBase);
        this.mesesContrato = mesesContrato;
    }

    @Override
    public Object calcularSalario() {
        double salarioBase = 0;
        return salarioBase;
    }
}
