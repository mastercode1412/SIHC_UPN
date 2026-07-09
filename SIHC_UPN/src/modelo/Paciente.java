package modelo;

import java.time.LocalDate;

public class Paciente extends Persona {

    // ATRIBUTOS
    
    private int idPaciente;
    private LocalDate fechaNacimiento;
    private String genero;

    // CONSTRUCTOR VACÍO
    
    public Paciente() {

    }

    // CONSTRUCTOR COMPLETO
    
    public Paciente(int idPaciente,
                    String nombres,
                    String apellidos,
                    String dni,
                    String telefono,
                    String direccion,
                    LocalDate fechaNacimiento,
                    String genero) {

        super(nombres,
              apellidos,
              dni,
              telefono,
              direccion);

        this.idPaciente = idPaciente;
        this.fechaNacimiento = fechaNacimiento;
        this.genero = genero;

    }

     // GETTERS Y SETTERS
    
    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    // POLIMORFISMO
    
    @Override
    public void mostrarDatos() {

        System.out.println("===== PACIENTE =====");
        System.out.println("ID Paciente   : " + idPaciente);
        System.out.println("Nombres       : " + nombres);
        System.out.println("Apellidos     : " + apellidos);
        System.out.println("DNI           : " + dni);
        System.out.println("Teléfono      : " + telefono);
        System.out.println("Dirección     : " + direccion);
        System.out.println("Nacimiento    : " + fechaNacimiento);
        System.out.println("Género        : " + genero);

    }
    
 // MÉTODO toString()

    @Override
    public String toString() {

        return nombres + " " + apellidos;

    }

}