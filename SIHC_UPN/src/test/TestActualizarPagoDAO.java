package test;

import java.time.LocalDate;

import dao.PagoDAO;
import modelo.Cita;
import modelo.Pago;

public class TestActualizarPagoDAO {

    public static void main(String[] args) {

        // CREAR CITA
        
        Cita cita = new Cita();

        // Debe existir y corresponder al pago
        cita.setIdCita(23);

        // CREAR PAGO
        
        Pago pago = new Pago();

        // Debe existir este ID
        pago.setIdPago(22);

        pago.setMonto(250.00);

        pago.setFechaPago(
                LocalDate.of(2026, 7, 20));

        pago.setMetodoPago("Yape");

        pago.setCita(cita);

        // ACTUALIZAR PAGO
        
        PagoDAO dao = new PagoDAO();

        boolean actualizado = dao.actualizar(pago);

        // RESULTADO
       
        if (actualizado) {

            System.out.println("==================================");
            System.out.println("PAGO ACTUALIZADO");
            System.out.println("==================================");

        } else {

            System.out.println("==================================");
            System.out.println("NO SE PUDO ACTUALIZAR");
            System.out.println("==================================");

        }

    }

}