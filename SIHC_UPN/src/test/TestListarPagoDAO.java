package test;

import java.util.List;

import dao.PagoDAO;
import modelo.Pago;

public class TestListarPagoDAO {

    public static void main(String[] args) {

        PagoDAO dao = new PagoDAO();

        List<Pago> lista = dao.listar();

        System.out.println("====================================");
        System.out.println("LISTA DE PAGOS");
        System.out.println("====================================");

        for (Pago pago : lista) {

            System.out.println("ID Pago       : " + pago.getIdPago());
            System.out.println("Monto         : " + pago.getMonto());
            System.out.println("Fecha Pago    : " + pago.getFechaPago());
            System.out.println("Método Pago   : " + pago.getMetodoPago());
            System.out.println("ID Cita       : " + pago.getCita().getIdCita());

            System.out.println("------------------------------------");

        }

    }

}