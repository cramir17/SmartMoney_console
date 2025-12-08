package dominio;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


// la convencion es en singular y la primera letra con mayuscula
public class CategoriaGasto {


    // Atributos / variables
    private int id;
    private String _nombreCategoria;
    private String _tipoCategoria; // Fijo o Variable

    // Costructores

    public CategoriaGasto(String nombreCategoria, String tipoCategoria) {
        _nombreCategoria = nombreCategoria;
        _tipoCategoria = tipoCategoria;
    }

    // Metodos que accines va a ejecutar
    // void objeto () {}

// separar las responsabilidades de este metodo. Llevarme la interacción con el usuario al main.java y reformular este metodo
    // public static registrarCategoria(String nombre, String tipoCategoria, CategoriaGasto cat) {...}



    public static CategoriaGasto registrarCategoria(String nombreCategoria, String tipoCategoria) {

        CategoriaGasto cat = new CategoriaGasto(nombreCategoria, tipoCategoria);
        System.out.println("Categoría registrada: " + cat.getNombreCategoria() + ", Tipo: " + cat.getTipoCategoria());
        return cat;

    }



    // Crear los Getters y los Setters para todos los atributos
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }


    public String getNombreCategoria() {
        return _nombreCategoria;
    }
    public void setNombreCategoria(String nombreCategoria) {
        _nombreCategoria = nombreCategoria;
    }

    public String getTipoCategoria() {
        return _tipoCategoria;
    }
    public void setTipoCategoria(String tipoCategoria) {
        _tipoCategoria = tipoCategoria;
    }


}

