package Modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Membresia {
    private int idMenbresia;
    private int idSocio;
    private int idPlan;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private BigDecimal valorPagado;

    //Constructor
    public Membresia() {

    }

    public Membresia(int idMenbresia, int idSocio, int idPlan, LocalDate fechaInicio, LocalDate fechaFin, BigDecimal valorPagado) {
        this.idMenbresia = idMenbresia;
        this.idSocio = idSocio;
        this.idPlan = idPlan;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.valorPagado = valorPagado;
    }

    //Getter and Setter

    public int getIdMenbresia() {
        return idMenbresia;
    }

    public void setIdMenbresia(int idMenbresia) {
        this.idMenbresia = idMenbresia;
    }

    public int getIdSocio() {
        return idSocio;
    }

    public void setIdSocio(int idSocio) {
        this.idSocio = idSocio;
    }

    public int getIdPlan() {
        return idPlan;
    }

    public void setIdPlan(int idPlan) {
        this.idPlan = idPlan;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public BigDecimal getValorPagado() {
        return valorPagado;
    }

    public void setValorPagado(BigDecimal valorPagado) {
        this.valorPagado = valorPagado;
    }
    
   
}
