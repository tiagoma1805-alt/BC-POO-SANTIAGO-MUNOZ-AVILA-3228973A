package co.edu.sena.santiago.sem010203040506070809;

public interface Calificable {
    double calcularCosto();

    void agregarCalificacion(int estrellas, String comentario);

    double obtenerPromedioCalificaciones();
}
