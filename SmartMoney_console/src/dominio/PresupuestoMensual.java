package dominio;

import java.time.LocalDate;

public class PresupuestoMensual {
    //Atributos
    private int anio;
    private int mes;
    private double montoTotal;
    // public montoPorCategoria => map


   // Costructores,

    public PresupuestoMensual(int anio, int mes, double montoTotal) {
        this.anio = anio;
        this.mes = mes;
        this.montoTotal = montoTotal;
    }

    public PresupuestoMensual() {}

    // Métodos

    // Getters y Setters
    public int getAnio() {
        return anio;
    }
    public void setAnio(int anio) {
        this.anio = anio;
    }
    public int getMes() {
        return mes;
    }
    public void setMes(int mes) {
        this.mes = mes;
    }
    public double getMontoTotal() {
        return montoTotal;
    }
    public void setMontoTotal(double montoTotal) {
        this.montoTotal = montoTotal;
    }


    // metodo

    public PresupuestoMensual crearPresupuestoMensual(int anio, int mes, double montoTotal) {
        return new PresupuestoMensual(anio, mes, montoTotal);
    }

}
