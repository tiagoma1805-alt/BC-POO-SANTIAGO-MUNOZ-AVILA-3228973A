package co.edu.sena.santiago.sem010203040506070809;

public class agendallenaException extends Exception {

    public agendallenaException(String mensaje) {
        super(mensaje);
    }

    public agendallenaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
