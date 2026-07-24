package Modelo;

import java.math.BigDecimal;

public class Plan {
    private int idPlan;
    private String nombrePlan;
    private int duracionDias;
    private BigDecimal Valor;
    private Boolean activo;

    //Constructor
    public Plan() {

    }
    
    public Plan(int idPlan, String nombrePlan, int duracionDias, BigDecimal valor, Boolean activo) {
        this.idPlan = idPlan;
        this.nombrePlan = nombrePlan;
        this.duracionDias = duracionDias;
        Valor = valor;
        this.activo = activo;
    }
        
        //Getter and Setter

    public int getIdPlan() {
        return idPlan;
    }

    public void setIdPlan(int idPlan) {
        this.idPlan = idPlan;
    }

    public String getNombrePlan() {
        return nombrePlan;
    }

    public void setNombrePlan(String nombrePlan) {
        this.nombrePlan = nombrePlan;
    }

    public int getDuracionDias() {
        return duracionDias;
    }

    public void setDuracionDias(int duracionDias) {
        this.duracionDias = duracionDias;
    }

    public BigDecimal getValor() {
        return Valor;
    }

    public void setValor(BigDecimal valor) {
        Valor = valor;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}

    



    
