package test;

import java.util.List;

import dao.MedicoDAO;
import modelo.Medico;

public class TestListarMedicoDAO {

    public static void main(String[] args) {

        MedicoDAO dao = new MedicoDAO();

        List<Medico> lista = dao.listar();

        System.out.println("====================================");
        System.out.println("LISTA DE MÉDICOS");
        System.out.println("====================================");

        for (Medico medico : lista) {

            medico.mostrarDatos();

            System.out.println("------------------------------");

        }

    }

}