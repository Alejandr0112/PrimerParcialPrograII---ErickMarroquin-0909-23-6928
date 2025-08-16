public class Diagnostico {
    private String codigoDiagnostico;
    private String nombreDiagnostico;
    private String tipoDiagnostico;
    private String fechaDiagnostico;

    public Diagnostico(String codigoDiagnostico, String nombreDiagnostico, String tipoDiagnostico, String fechaDiagnostico) {
        this.codigoDiagnostico = codigoDiagnostico;
        this.nombreDiagnostico = nombreDiagnostico;
        this.tipoDiagnostico = tipoDiagnostico;
        this.fechaDiagnostico = fechaDiagnostico;
    }

    // Getters y Setters
    public String getCodigoDiagnostico() { return codigoDiagnostico; }
    public void setCodigoDiagnostico(String codigoDiagnostico) { this.codigoDiagnostico = codigoDiagnostico; }

    public String getNombreDiagnostico() { return nombreDiagnostico; }
    public void setNombreDiagnostico(String nombreDiagnostico) { this.nombreDiagnostico = nombreDiagnostico; }

    public String getTipoDiagnostico() { return tipoDiagnostico; }
    public void setTipoDiagnostico(String tipoDiagnostico) { this.tipoDiagnostico = tipoDiagnostico; }

    public String getFechaDiagnostico() { return fechaDiagnostico; }
    public void setFechaDiagnostico(String fechaDiagnostico) { this.fechaDiagnostico = fechaDiagnostico; }
}
