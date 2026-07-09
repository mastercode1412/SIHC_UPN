package test;

import dao.PagoDAO;
import modelo.Pago;

public class TestBuscarPagoDAO {

    public static void main(String[] args) {

        PagoDAO dao = new PagoDAO();

        // Debe existir este ID
        Pago pago = dao.buscar(22);

        if (pago != null) {

            System.out.println("==================================");
            System.out.println("PAGO ENCONTRADO");
            System.out.println("==================================");

            System.out.println("ID Pago        : " + pago.getIdPago());
            System.out.println("Monto          : " + pago.getMonto());
            System.out.println("Fecha Pago     : " + pago.getFechaPago());
            System.out.println("Método Pago    : " + pago.getMetodoPago());
            System.out.println("ID Cita        : " + pago.getCita().getIdCita());

        } else {

            System.out.println("==================================");
            System.out.println("PAGO NO ENCONTRADO");
            System.out.println("==================================");

        }

    }

}