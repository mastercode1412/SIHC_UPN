package test;

import java.util.List;

import dao.EspecialidadDAO;
import modelo.Especialidad;

public class TestListarEspecialidadDAO {

    public static void main(String[] args) {

        // LISTAR ESPECIALIDADES
        
        EspecialidadDAO dao = new EspecialidadDAO();

        List<Especialidad> listaEspecialidades = dao.listar();

        // RESULTADO
        
        if (!listaEspecialidades.isEmpty()) {

            System.out.println("==========================================");
            System.out.println("LISTA DE ESPECIALIDADES");
            System.out.println("==========================================");

            for (Especialidad especialidad : listaEspecialidades) {

                System.out.println("ID              : "
                        + especialidad.getIdEspecialidad());

                System.out.println("Nombre          : "
                        + especialidad.getNombreEspecialidad());

                System.out.println("Descripción     : "
                        + especialidad.getDescripcion());

                System.out.println("------------------------------------------");

            }

            System.out.println("Total de registros : "
                    + listaEspecialidades.size());

        } else {

            System.out.println("==========================================");
            System.out.println("NO EXISTEN ESPECIALIDADES REGISTRADAS");
            System.out.println("==========================================");

        }

    }

}