package dominio;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


// la convencion es en singular y la primera letra con mayuscula
public class CategoriaGasto {


    // Atributos / variables
    private int id;
    private List descripcion;
    private String nombreCategoria;
    private String tipoCategoria; // Fijo o Variable

    // Costructores, Getters, Setters

    public CategoriaGasto(String nombreCategoria, String tipoCategoria) {
        this.nombreCategoria = nombreCategoria;
        this.tipoCategoria = tipoCategoria;
    }

    // Metodos que accines va a ejecutar
    // void objeto () {}

// separar las responsabilidades de este método. Llevarme la interacción con el usuario al main.java y reformular este metodo
    // public static registrarCategoria(String nombre, String tipoCategoria, CategoriaGasto cat) {...}


    public static CategoriaGasto registrarCategoria() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nombre de la categoría: ");
        String nombre = sc.nextLine();
        System.out.print("Tipo (FIJO/VARIABLE): ");
        String tipoCategoria = sc.nextLine();
        CategoriaGasto cat = new CategoriaGasto(nombre, tipoCategoria);
        System.out.println("Categoría registrada: " + cat.getCompleto());
        return cat;
    }

    public static void registrarCategoria(Scanner sc, List<CategoriaGasto> categorias) {
        System.out.print("Nombre de la categoría: ");
        String nombre = sc.nextLine();
        System.out.print("Tipo (FIJO/VARIABLE): ");
        String tipo = sc.nextLine();
        CategoriaGasto cat = new CategoriaGasto(nombre, tipo);
        categorias.add(cat);
        System.out.println("Categoría registrada: " + cat);
    }

    // Crear los Getters y los Setters para todos los atributos

    public void getNombreCategoria() {
        System.out.println("Nombre de Categoria: " + this.nombreCategoria);
    }


    public void getTipoCategoria() {
        System.out.println("Tipo de Categoria: " + this.tipoCategoria);
    }

    public String getCompleto() {
        return "Nombre de Categoria: " + this.nombreCategoria + ", Tipo de Categoria: " + this.tipoCategoria;

    }

}




