package co.edu.sena.santiago.sem010203040506070809;

public class class2 {

    private String codigoServicio;
    private String tipoPlaga;
    private double precioBase;
    private int areaMetros;
    private boolean certificadoIncluido;

    // Constructor completo
    public class2(String codigoServicio, String tipoPlaga,
                              double precioBase, int areaMetros, boolean certificado) {
        setCodigoServicio(codigoServicio);
        setTipoPlaga(tipoPlaga);
        setPrecioBase(precioBase);
        setAreaMetros(areaMetros);
        this.certificadoIncluido = certificado;
    }

    // Constructor básico
    public class2(String codigoServicio, String tipoPlaga,
                              double precioBase, int areaMetros) {
        this(codigoServicio, tipoPlaga, precioBase, areaMetros, true);
    }

    // Getters
    public String getCodigoServicio() {
        return codigoServicio;
    }

    public String getTipoPlaga() {
        return tipoPlaga;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public int getAreaMetros() {
        return areaMetros;
    }

    public boolean isCertificadoIncluido() {
        return certificadoIncluido;
    }

    // Setters con validación
    public void setCodigoServicio(String codigoServicio) {
        if (codigoServicio == null || codigoServicio.length() < 3) {
            throw new IllegalArgumentException("Código inválido");
        }
        this.codigoServicio = codigoServicio;
    }

    public void setTipoPlaga(String tipoPlaga) {
        if (tipoPlaga == null || tipoPlaga.isEmpty()) {
            throw new IllegalArgumentException("Tipo de plaga inválido");
        }
        this.tipoPlaga = tipoPlaga;
    }

    public void setPrecioBase(double precioBase) {
        if (precioBase <= 0) {
            throw new IllegalArgumentException("Precio debe ser positivo");
        }
        this.precioBase = precioBase;
    }

    public void setAreaMetros(int areaMetros) {
        if (areaMetros <= 0) {
            throw new IllegalArgumentException("Área inválida");
        }
        this.areaMetros = areaMetros;
    }

    public void setCertificadoIncluido(boolean certificadoIncluido) {
        this.certificadoIncluido = certificadoIncluido;
    }

    // Método de negocio
    public double calcularCostoTotal() {
        return precioBase * areaMetros;
    }
}
