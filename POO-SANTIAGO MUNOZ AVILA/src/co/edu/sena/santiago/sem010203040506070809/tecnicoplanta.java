package co.edu.sena.santiago.sem010203040506070809;

public class tecnicoplanta extends Tecnico {

    private int anosAntiguedad;

    public tecnicoplanta(String nombre, String identificacion,
                         double salarioBase, int anosAntiguedad) {
        super(nombre, identificacion, salarioBase);
        this.anosAntiguedad = anosAntiguedad;
    }

    @Override
    public Object calcularSalario() {
        double salarioBase = 0;
        double bono = salarioBase * 0.05 * anosAntiguedad;
        return salarioBase + bono;
    }
}
