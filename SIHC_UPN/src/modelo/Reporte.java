package modelo;

import java.time.LocalDate;

public class Reporte {

    // ATRIBUTOS
    
    private int idReporte;
    private String nombreReporte;
    private String tipoReporte;
    private LocalDate fechaGeneracion;

    // CONSTRUCTOR VACÍO
    
    public Reporte() {

    }

    // CONSTRUCTOR COMPLETO
    
    public Reporte(int idReporte,
                   String nombreReporte,
                   String tipoReporte,
                   LocalDate fechaGeneracion) {

        this.idReporte = idReporte;
        this.nombreReporte = nombreReporte;
        this.tipoReporte = tipoReporte;
        this.fechaGeneracion = fechaGeneracion;

    }

    // GETTERS Y SETTERS
    
    public int getIdReporte() {
        return idReporte;
    }

    public void setIdReporte(int idReporte) {
        this.idReporte = idReporte;
    }

    public String getNombreReporte() {
        return nombreReporte;
    }

    public void setNombreReporte(String nombreReporte) {
        this.nombreReporte = nombreReporte;
    }

    public String getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(String tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    public LocalDate getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(LocalDate fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    // MÉTODOS
   
    public void generarReporte() {

        System.out.println("Reporte generado correctamente.");

    }

    public void exportarPDF() {

        System.out.println("Exportando reporte a PDF...");

    }

    public void exportarExcel() {

        System.out.println("Exportando reporte a Excel...");

    }

    @Override
    public String toString() {

        return nombreReporte;

    }

}