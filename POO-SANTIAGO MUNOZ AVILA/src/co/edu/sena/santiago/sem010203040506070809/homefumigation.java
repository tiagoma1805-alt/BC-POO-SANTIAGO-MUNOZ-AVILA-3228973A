package co.edu.sena.santiago.sem010203040506070809;

public class homefumigation extends fumigationservice
        implements Programable, Calificable {

    private int calificaciones = 0;
    private int totalPuntos = 0;

    public homefumigation(String cliente, double precioBase, int areaMetros) {
        super(cliente, (int) precioBase, areaMetros);
    }

    @Override
    public double calcularCostoTotal() {
        double precioBase = 0;
        double areaMetros = 0;
        return precioBase + (areaMetros * 2000);
    }

    @Override
    public void programarServicio(String fecha) {
        System.out.println("Servicio hogar programado para: " + fecha);
    }

    @Override
    public void agregarCalificacion(int estrellas, String comentario) {
        totalPuntos += estrellas;
        calificaciones++;
    }

    @Override
    public double obtenerPromedioCalificaciones() {
        return calificaciones == 0 ? 0 : (double) totalPuntos / calificaciones;
    }
}
