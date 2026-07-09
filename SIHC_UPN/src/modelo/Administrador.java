package modelo;

public class Administrador extends Persona {

    // ATRIBUTOS
    
    private int idAdministrador;

    // CONSTRUCTOR VACÍO
    
    public Administrador() {

    }

    // CONSTRUCTOR COMPLETO
    
    public Administrador(int idAdministrador,
                         String nombres,
                         String apellidos,
                         String dni,
                         String telefono,
                         String direccion) {

        super(nombres,
              apellidos,
              dni,
              telefono,
              direccion);

        this.idAdministrador = idAdministrador;
    }

    // GETTERS Y SETTERS
    
    public int getIdAdministrador() {
        return idAdministrador;
    }

    public void setIdAdministrador(int idAdministrador) {
        this.idAdministrador = idAdministrador;
    }

    // MÉTODOS PROPIOS
    
    public void gestionarUsuarios() {

        System.out.println("Gestionando usuarios...");

    }

    public void generarReportes() {

        System.out.println("Generando reportes...");

    }

    public void gestionarMedicos() {

        System.out.println("Gestionando médicos...");

    }

    public void gestionarEspecialidades() {

        System.out.println("Gestionando especialidades...");

    }

    // POLIMORFISMO
    
    @Override
    public void mostrarDatos() {

        System.out.println("===== ADMINISTRADOR =====");
        System.out.println("ID             : " + idAdministrador);
        System.out.println("Nombres        : " + nombres);
        System.out.println("Apellidos      : " + apellidos);
        System.out.println("DNI            : " + dni);
        System.out.println("Teléfono       : " + telefono);
        System.out.println("Dirección      : " + direccion);

    }

}