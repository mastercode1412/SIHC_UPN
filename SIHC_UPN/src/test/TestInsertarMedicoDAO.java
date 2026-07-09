package test;

import dao.MedicoDAO;
import modelo.Especialidad;
import modelo.Medico;

public class TestInsertarMedicoDAO {

    public static void main(String[] args) {

        // CREAR ESPECIALIDAD
        
        Especialidad especialidad = new Especialidad();

        especialidad.setIdEspecialidad(1);

        // CREAR MÉDICO
        
        Medico medico = new Medico();

        medico.setNombres("Carlos");

        medico.setApellidos("Ramirez");

        medico.setColegiatura("CMP987654");

        medico.setEspecialidad(especialidad);

        // INSERTAR MÉDICO
        
        MedicoDAO dao = new MedicoDAO();

        boolean registrado = dao.insertar(medico);

        // RESULTADO
        
        if (registrado) {

            System.out.println("==================================");
            System.out.println("MÉDICO REGISTRADO");
            System.out.println("==================================");

        } else {

            System.out.println("==================================");
            System.out.println("NO SE PUDO REGISTRAR");
            System.out.println("==================================");

        }

    }

}