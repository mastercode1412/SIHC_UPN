package test;

import java.time.LocalDate;

import dao.PagoDAO;
import modelo.Cita;
import modelo.Pago;

public class TestInsertarPagoDAO {

    public static void main(String[] args) {

        // CREAR CITA
        
        Cita cita = new Cita();

        // Debe existir y NO tener un pago asociado
        cita.setIdCita(23);

        // CREAR PAGO
        
        Pago pago = new Pago();

        pago.setMonto(180.00);

        pago.setFechaPago(
                LocalDate.of(2026, 7, 15));

        pago.setMetodoPago("Transferencia");

        pago.setCita(cita);

        // INSERTAR PAGO
        
        PagoDAO dao = new PagoDAO();

        boolean registrado = dao.insertar(pago);

        // RESULTADO
       
        if (registrado) {

            System.out.println("==================================");
            System.out.println("PAGO REGISTRADO");
            System.out.println("==================================");

        } else {

            System.out.println("==================================");
            System.out.println("NO SE PUDO REGISTRAR");
            System.out.println("==================================");

        }

    }

}