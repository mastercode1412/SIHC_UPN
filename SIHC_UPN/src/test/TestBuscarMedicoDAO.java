package test;

import dao.MedicoDAO;
import modelo.Medico;

public class TestBuscarMedicoDAO {

    public static void main(String[] args) {

        MedicoDAO dao = new MedicoDAO();

        Medico medico = dao.buscar(1);

        if (medico != null) {

            System.out.println("==================================");
            System.out.println("MÉDICO ENCONTRADO");
            System.out.println("==================================");

            medico.mostrarDatos();

        } else {

            System.out.println("==================================");
            System.out.println("MÉDICO NO ENCONTRADO");
            System.out.println("==================================");

        }

    }

}