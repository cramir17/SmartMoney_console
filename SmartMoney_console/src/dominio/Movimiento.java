package dominio;

import java.time.LocalDate;
import java.util.Scanner;

public class Movimiento {

    //Atributos
    private int _id;
    private String _tipo;
    private double _monto;
    private LocalDate _fecha;
    private CategoriaGasto _categoria;
    private String _descripcion;


    // Costructores,

    public Movimiento(int id, String tipo, double monto, LocalDate fecha, CategoriaGasto categoria, String descripcion) {
        _id = id;
        _tipo = tipo;
        _monto = monto;
        _fecha = fecha;
        _categoria = categoria;
        _descripcion = descripcion;

    };

    // Metodos que accines va a ejecutar
    // void objeto () {}

    public static Movimiento registrarMovimiento() {
        Scanner sc = new Scanner(System.in);

        System.out.print("ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Tipo: ");
        String tipo = sc.nextLine();

        System.out.print("Monto: ");
        double monto = Double.parseDouble(sc.nextLine());

        System.out.print("Fecha (YYYY-MM-DD): ");
        LocalDate fecha = LocalDate.parse(sc.nextLine());

        System.out.print("Categoría: ");
        String nombreCategoria = sc.nextLine();

        System.out.print("Tipo de categoría (Fijo/Variable): ");
        String tipoCategoria = sc.nextLine();

        CategoriaGasto categoria = new CategoriaGasto(nombreCategoria, tipoCategoria);

        System.out.print("Descripción: ");
        String descripcion = sc.nextLine();

        Movimiento mov = new Movimiento(id, tipo, monto, fecha, categoria, descripcion);
        System.out.println("Categoría registrada: " + mov.getCompleto());
        return mov;
    }


    // Getters, Setters

    public String getCompleto() {
        return "ID: " + _id + ", Tipo: " + _tipo + ", Monto: " + _monto + ", Fecha: " + _fecha + ", Categoría: " + _categoria.getCompleto() + ", Descripcion: " + _descripcion;
    }

    public int getId() {
        return _id;
    }
    public void setId(int id) {
        _id = id;
    }
    public String getTipo() {
        return _tipo;
    }
    public void setTipo(String tipo) {
        _tipo = tipo;
    }
    public double getMonto() {
        return _monto;
    }
    public void setMonto(double monto) {
        _monto = monto;
    }
    public LocalDate getFecha() {
        return _fecha;
    }
    public void setFecha(LocalDate fecha) {
        _fecha = fecha;
    }
    public CategoriaGasto getCategoria() {
        return _categoria;
    }
    public void setCategoria(CategoriaGasto categoria) {
        _categoria = categoria;
    }
    public String getDescripcion() {
        return _descripcion;
    }
    public void setDescripcion(String descripcion) {
        _descripcion = descripcion;
    }




        



}
