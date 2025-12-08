package dominio;

import java.util.Map;
import java.util.Scanner;


public class ResumenMensual {
    int anio;
    int mes;
    double totalIngresos;
    double totalGastos;
    double totalSaldo;
    double presupuesoMensual;
    Map<String, Double> gastosPorCategoria;
    String advertencia;




    // constructor

    public ResumenMensual(int anio, int mes, double totalIngresos, double totalGastos, double totalSaldo, double presupuesoMensual, String advertencia) {
        this.anio = anio;
        this.mes = mes;
        this.totalIngresos = totalIngresos;
        this.totalGastos = totalGastos;
        this.totalSaldo = totalSaldo;
        this.presupuesoMensual = presupuesoMensual;
        this.advertencia = advertencia;
    }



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
    public double getTotalIngresos() {
        return totalIngresos;
    }
    public void setTotalIngresos(double totalIngresos) {
        this.totalIngresos = totalIngresos;
    }
    public double getTotalGastos() {
        return totalGastos;
    }
    public void setTotalGastos(double totalGastos) {
        this.totalGastos = totalGastos;
    }
    public double getTotalSaldo() {
        return totalSaldo;
    }
    public void setTotalSaldo(double totalSaldo) {
        this.totalSaldo = totalSaldo;
    }
    public double getPresupuesoMensual() {
        return presupuesoMensual;
    }
    public void setPresupuesoMensual(double presupuesoMensual) {
        this.presupuesoMensual = presupuesoMensual;
    }

    public String getAdvertencia() {
        return advertencia;
    }
    public void setAdvertencia(String advertencia) {
        this.advertencia = advertencia;
    }

    // metodos
     public void agregarIngreso(double monto) {
        totalIngresos = totalIngresos + monto;
     }

    public void agregarGasto(double monto) {
        totalGastos = totalGastos + monto;
    }

    public void actualizarSaldo() {
        totalSaldo = totalIngresos - totalGastos;
    }

    // metodos

    public void obtenerDetalleResumen() {
        IO.println("Año: " + anio);
        IO.println("Mes: " + mes);
        IO.println("Ingresos: " + totalIngresos);
        IO.println("Gastos: " + totalGastos);
        IO.println("Saldo: " + totalSaldo);
        IO.println("Presupuesto: " + presupuesoMensual);
    }

}


