package co.edu.sena.santiago.sem010203040506070809;

public class newclass1 {

    private String idTecnico;
    private String nombre;
    private boolean certificado;

    public newclass1(String idTecnico, String nombre, boolean certificado) {
        this.idTecnico = idTecnico;
        this.nombre = nombre;
        this.certificado = certificado;
    }

    public String obtenerInformacion() {
        return "Técnico: " + nombre + " | Certificado: " + (certificado ? "Sí" : "No");
    }

    public String getIdTecnico() {
        return idTecnico;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isCertificado() {
        return certificado;
    }

    public void setCertificado(boolean certificado) {
        this.certificado = certificado;
    }
}
