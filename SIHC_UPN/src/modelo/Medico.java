package modelo;

public class Medico extends Persona {

    // ATRIBUTOS
    
    private int idMedico;
    private String colegiatura;
    private Especialidad especialidad;

    // CONSTRUCTOR VACÍO
    
    public Medico() {

    }

    // CONSTRUCTOR COMPLETO
    
    public Medico(int idMedico,
                  String nombres,
                  String apellidos,
                  String dni,
                  String telefono,
                  String direccion,
                  String colegiatura,
                  Especialidad especialidad) {

        super(nombres,
              apellidos,
              dni,
              telefono,
              direccion);

        this.idMedico = idMedico;
        this.colegiatura = colegiatura;
        this.especialidad = especialidad;
    }

    // GETTERS Y SETTERS
    
    public int getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(int idMedico) {
        this.idMedico = idMedico;
    }

    public String getColegiatura() {
        return colegiatura;
    }

    public void setColegiatura(String colegiatura) {
        this.colegiatura = colegiatura;
    }

    public Especialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }

    // POLIMORFISMO
    
    @Override
    public void mostrarDatos() {

        System.out.println("===== MÉDICO =====");
        System.out.println("ID Médico      : " + idMedico);
        System.out.println("Nombres        : " + nombres);
        System.out.println("Apellidos      : " + apellidos);
        System.out.println("DNI            : " + dni);
        System.out.println("Teléfono       : " + telefono);
        System.out.println("Dirección      : " + direccion);
        System.out.println("Colegiatura    : " + colegiatura);

        if (especialidad != null) {
            System.out.println("Especialidad   : " + especialidad.getNombreEspecialidad());
        }
    }
    
    // MÉTODO toString()

    @Override
    public String toString() {

        return nombres + " " + apellidos;

    }

}