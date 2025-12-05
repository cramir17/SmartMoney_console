import dominio.CategoriaGasto;
import dominio.Movimiento;

import java.util.Scanner;


List<CategoriaGasto> _categorias = new ArrayList<>();
List<Movimiento> _movimientos = new ArrayList<>();

void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.

    boolean exit = false;


    while(!exit) {
        menu();

        Scanner sc = new Scanner(System.in);


        IO.println("Ingrese el número de la opción elegida: ");
        int valor1 = sc.nextInt();

        if (valor1 == 1) {
            opcionAgregarCategoria();

        } else if (valor1 == 2) {
            opcionRegistrarMovimientos();
        }

        else if (valor1 == 9) {
            IO.println("*********************************");
            IO.println("Categorías");
            IO.println("*********************************");

            for (int i = 0; i < _categorias.size(); i++) {
                CategoriaGasto categoria = _categorias.get(i);
                IO.println(categoria.getCompleto());
            }
            IO.println("*********************************");
            IO.println("Movimientos");
            IO.println("*********************************");
            for (int i = 0; i < _movimientos.size(); i++) {
                Movimiento movimiento = _movimientos.get(i);
                IO.println(movimiento.getCompleto());
            }
        }

        else{
            exit = true;
        }
        IO.println("============================");
    }
    IO.println("Termina Ejecucuón");

}

private  void menu() {
    IO.println("=== Gestor de Finanzas Personales ===");
    IO.println("Presione el número del módulo al que desea continuar: ");
    IO.println(" 1. para Registrar categoría");
    IO.println(" 2. para Registrar movimiento (ingreso/gasto)");
    IO.println(" 3. para Listar movimientos de un mes");
    IO.println(" 4. para Ver resumen de un mes");
    IO.println(" 5. para Configurar presupuesto mensual");
    IO.println(" 6. para Comparar gastos vs presupuesto");
    IO.println(" 0. para Salir");

}


CategoriaGasto categoria = new CategoriaGasto("", "");
CategoriaGasto x = CategoriaGasto.registrarCategoria();

String J = categoria.mostrar();

CategoriaGasto z = categoria.registrarCategoria();

private void opcionAgregarCategoria(){
    _categorias.add(CategoriaGasto.registrarCategoria());

}

private void opcionRegistrarMovimientos(){
    _movimientos.add(Movimiento.registrarMovimiento());
}

