package co.edu.sena.santiago.sem010203040506070809;

import java.time.LocalDate;

public class fumigationservice extends service {

    private String tipoPlaga;

    public fumigationservice(String codigo, client cliente,
                              LocalDate fecha, double precio, String tipoPlaga) {
        super("Residencial", 80, 150000);
        this.tipoPlaga = tipoPlaga;
    }

    public fumigationservice(String fumigaciónGeneral, int i, int i1) {
        super("Residencial", 80, 150000);
    }

    public static void setPrecioBase(int i) {

    }

    public double calcularCosto() {

        return 0;
    }

    @Override
    public String getTipoServicio() {
        return "Fumigación - " + tipoPlaga;
    }
}
