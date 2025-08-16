public class Enfermedad {
    private String codigoEnfermedad;
    private String descripcion;
    private String sintomas;

    public Enfermedad(String codigoEnfermedad, String descripcion, String sintomas) {
        this.codigoEnfermedad = codigoEnfermedad;
        this.descripcion = descripcion;
        this.sintomas = sintomas;
    }

    public String getCodigoEnfermedad() { return codigoEnfermedad; }
    public void setCodigoEnfermedad(String codigoEnfermedad) { this.codigoEnfermedad = codigoEnfermedad; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getSintomas() { return sintomas; }
    public void setSintomas(String sintomas) { this.sintomas = sintomas; }
}
