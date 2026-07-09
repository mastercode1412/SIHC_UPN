package modelo;

public class HistorialClinico {

    // ATRIBUTOS
    
    private int idHistorial;
    private String diagnostico;
    private String tratamiento;
    private String observaciones;
    private Paciente paciente;

    // CONSTRUCTOR VACÍO
    
    public HistorialClinico() {

    }

    // CONSTRUCTOR COMPLETO
    
    public HistorialClinico(int idHistorial,
                            String diagnostico,
                            String tratamiento,
                            String observaciones,
                            Paciente paciente) {

        this.idHistorial = idHistorial;
        this.diagnostico = diagnostico;
        this.tratamiento = tratamiento;
        this.observaciones = observaciones;
        this.paciente = paciente;

    }

    // GETTERS Y SETTERS
    
    public int getIdHistorial() {
        return idHistorial;
    }

    public void setIdHistorial(int idHistorial) {
        this.idHistorial = idHistorial;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    // MÉTODOS
    
    public void registrarDiagnostico(String diagnostico) {

        this.diagnostico = diagnostico;

    }

    public void registrarTratamiento(String tratamiento) {

        this.tratamiento = tratamiento;

    }

    public void actualizarObservaciones(String observaciones) {

        this.observaciones = observaciones;

    }

    @Override
    public String toString() {

        return "Historial Clínico N° " + idHistorial;

    }

}