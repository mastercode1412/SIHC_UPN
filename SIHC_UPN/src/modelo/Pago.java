package modelo;

import java.time.LocalDate;

public class Pago {

    // ATRIBUTOS
    
    private int idPago;
    private double monto;
    private LocalDate fechaPago;
    private String metodoPago;
    private Cita cita;

    // CONSTRUCTOR VACÍO
    
    public Pago() {

    }

    // CONSTRUCTOR COMPLETO
    
    public Pago(int idPago,
                double monto,
                LocalDate fechaPago,
                String metodoPago,
                Cita cita) {

        this.idPago = idPago;
        this.monto = monto;
        this.fechaPago = fechaPago;
        this.metodoPago = metodoPago;
        this.cita = cita;
    }

    // GETTERS Y SETTERS
    
    public int getIdPago() {
        return idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {

        if (monto >= 0) {
            this.monto = monto;
        }

    }

    public LocalDate getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(LocalDate fechaPago) {
        this.fechaPago = fechaPago;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public Cita getCita() {
        return cita;
    }

    public void setCita(Cita cita) {
        this.cita = cita;
    }

    // MÉTODOS
    
    public void registrarPago() {

        System.out.println("Pago registrado correctamente.");

    }

    public void generarComprobante() {

        System.out.println("Comprobante generado.");

    }

    @Override
    public String toString() {

        return "Pago N° " + idPago;

    }

}