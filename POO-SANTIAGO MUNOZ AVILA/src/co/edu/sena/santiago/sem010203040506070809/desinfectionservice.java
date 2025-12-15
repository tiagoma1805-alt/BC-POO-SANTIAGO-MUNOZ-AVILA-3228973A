package co.edu.sena.santiago.sem010203040506070809;

import java.time.LocalDate;

public class desinfectionservice extends service {

    private boolean certificado;

    public desinfectionservice(String codigo, client cliente,
                                LocalDate fecha, double precio, boolean certificado) {
        super("Residencial", 80, 150000);
        this.certificado = certificado;
    }

    public desinfectionservice(String desinfecciónDeEspacios, int i, int i1) {
        super("Residencial", 80, 150000);
    }

    public double calcularCosto() {

        return 0;
    }

    @Override
    public String getTipoServicio() {
        return certificado ? "Desinfección con certificado"
                : "Desinfección básica";
    }
}
