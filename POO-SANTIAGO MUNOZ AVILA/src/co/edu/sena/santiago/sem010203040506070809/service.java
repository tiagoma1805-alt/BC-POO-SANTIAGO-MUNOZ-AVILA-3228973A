package co.edu.sena.santiago.sem010203040506070809;

public abstract class service {

    protected String codigo;
    protected String tipo;
    protected int area;
    protected double precioBase;

    public service(String codigo, int area, double precioBase) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.area = area;
        this.precioBase = precioBase;
    }

    public void mostrarInfo() {
        System.out.println("Código: " + codigo);
        System.out.println("Tipo: " + tipo);
        System.out.println("Área: " + area + " m2");
        System.out.println("Precio base: $" + precioBase);
    }

    public abstract double calcularCosto();

    public abstract String getTipoServicio();
}
