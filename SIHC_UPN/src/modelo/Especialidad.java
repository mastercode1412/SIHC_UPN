package modelo;

public class Especialidad {

    // ATRIBUTOS
    
    private int idEspecialidad;
    private String nombreEspecialidad;
    private String descripcion;

    // CONSTRUCTOR VACÍO
    
    public Especialidad() {

    }

    // CONSTRUCTOR COMPLETO
    
    public Especialidad(int idEspecialidad,
                        String nombreEspecialidad,
                        String descripcion) {

        this.idEspecialidad = idEspecialidad;
        this.nombreEspecialidad = nombreEspecialidad;
        this.descripcion = descripcion;

    }

    // GETTERS Y SETTERS
    
    public int getIdEspecialidad() {
        return idEspecialidad;
    }

    public void setIdEspecialidad(int idEspecialidad) {
        this.idEspecialidad = idEspecialidad;
    }

    public String getNombreEspecialidad() {
        return nombreEspecialidad;
    }

    public void setNombreEspecialidad(String nombreEspecialidad) {
        this.nombreEspecialidad = nombreEspecialidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    // toString()
    
    @Override
    public String toString() {

        return nombreEspecialidad;

    }

}