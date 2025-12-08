import dominio.CategoriaGasto;
import dominio.Movimiento;
import dominio.PresupuestoMensual;
import dominio.ResumenMensual;

import java.util.Scanner;


List<CategoriaGasto> _categorias = new ArrayList<>();
List<Movimiento> _movimientos = new ArrayList<>();
List<PresupuestoMensual> _presupuestos = new ArrayList<>();
List<ResumenMensual> _resumenes = new ArrayList<>();

void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.

    boolean exit = false;


    while (!exit) {
        menu();

        Scanner sc = new Scanner(System.in);


        IO.println("");
        IO.println("Ingrese el número de la opción elegida: ");
        int valor1 = sc.nextInt();

        if (valor1 == 1) {
            menuCategorias();

        } else if (valor1 == 2) {
            opcionRegistrarMovimientos();

        } else if (valor1 == 3) {
            listarMovimientosPorMes();
        } else if (valor1 == 4) {
            crearResumenPorMes();

        } else if (valor1 == 5) {
            menuPresupuestos();

        } else if (valor1 == 6) {
            mostrarGastosVsPresupuestos();
        } else if (valor1 == 8) {
            llenarInformacion();
        } else {
            exit = true;
        }
        IO.println("=======================================");
    }
    IO.println("Termina Ejecucuón");

}

private void menu() {
    IO.println("***************************************");
    IO.println("          === Smart Money ===");
    IO.println("***************************************");
    IO.println("");
    IO.println("Ingrese el número del módulo al que desea continuar: ");
    IO.println("");
    IO.println(" 1. para el Menú de Categorías");
    IO.println(" 2. para registrar movimientos (ingreso/gasto)");
    IO.println(" 3. para generar un informe de movimientos de un mes");
    IO.println(" 4. para ver un resumen de gestión por mes");
    IO.println(" 5. para el Menu de Presupuestos");
    IO.println(" 6. para comparar Gastos vs Presupuesto");
    IO.println(" 8. para usar base de datos ficticia");
    IO.println(" 0. para Salir");

}

private void menuCategorias() {
    IO.println("*********************************");
    IO.println("Menú de Categorías");
    IO.println("*********************************");
    IO.println("");
    IO.println("Ingrese el número de la opción elegida: ");
    IO.println("");
    IO.println(" 1. para Crear categoría del movimiento");
    IO.println(" 2. para Ver categorías creadas");
    IO.println(" 3. para regresar a el menu principal");

    Scanner sc = new Scanner(System.in);


    IO.println("Ingrese el número de la opción elegida: ");
    int valor1 = sc.nextInt();

    if (valor1 == 1) {
        opcionAgregarCategoria();

    } else if (valor1 == 2) {
        verCategorias();

    } else if (valor1 == 3) {
        menu();
    } else {
        IO.println("Opcion no permitida");
        menuCategorias();
    }
}

private void verCategorias() {
    IO.println("*********************************");
    IO.println("Categorías Creadas");
    IO.println("*********************************");

    for (int i = 0; i < _categorias.size(); i++) {
        CategoriaGasto categoria = _categorias.get(i);
        IO.println(categoria.getNombreCategoria() + ", Tipo: " + categoria.getTipoCategoria());
    }

}

private void opcionAgregarCategoria() {
    Scanner sc = new Scanner(System.in);
    IO.println("*********************************");
    IO.println("Agregar Categoría");
    IO.println("*********************************");
    IO.println("Indica con que estará relacionado el movimiento (por ejemplo educación o salario) y si es 'fijo' o es 'variable'");
    System.out.print("Nombre de la categoría: ");
    String nombre = sc.nextLine().trim().toUpperCase();
    IO.println("Elija el Tipo (FIJO ó VARIABLE): ");
    IO.println(" 1. para Fijo");
    IO.println(" 2. para Variable");
    int id = Integer.parseInt(sc.nextLine());

    String tipoCategoria = "";

    if (id == 1) {
        tipoCategoria = "Fijo";
    } else if (id == 2) {
        tipoCategoria = "Variable";
    } else
        System.out.print("Opción incorrecta");

    _categorias.add(CategoriaGasto.registrarCategoria(nombre, tipoCategoria));


    IO.println("Listado de categorias");
    for (int i = 0; i < _categorias.size(); i++) {
        CategoriaGasto categoria = _categorias.get(i);
        IO.println((i + 1) + ". Nombre: " + categoria.getNombreCategoria() + ", Tipo: " + categoria.getTipoCategoria());
    }
}


private void opcionRegistrarMovimientos() {
    Scanner sc = new Scanner(System.in);
    IO.println("*********************************");
    IO.println("Registrar Movimiento");
    IO.println("*********************************");
    IO.println("");

    System.out.print("Tipo: ");

    IO.println("Elija el Tipo (INGRESO ó GASTO): ");
    IO.println(" 1. para Ingreso");
    IO.println(" 2. para Gasto");
    IO.println(" 3. para Cancelar y regresar al menu principal");

    int val = Integer.parseInt(sc.nextLine());

    String tipoMovimiento = "";

    if (val == 1) {
        tipoMovimiento = "Ingreso";
    } else if (val == 2) {
        tipoMovimiento = "Gasto";
    } else if (val == 3) {
        main();
    } else
        System.out.print("Opción incorrecta");

    String tipo = tipoMovimiento;
    IO.println("Seleccionó " + tipo);

    System.out.print("Monto: ");
    double monto = Double.parseDouble(sc.nextLine());

    System.out.print("Fecha (YYYY-MM-DD): ");
    LocalDate fecha = LocalDate.parse(sc.nextLine());

    String nombreCategoria = "";
    String tipoCategoria = "";

    IO.println("Seleccione la categoria (el número de la opción): ");
    for (int i = 0; i < _categorias.size(); i++) {
        CategoriaGasto categoria = _categorias.get(i);
        IO.println((i + 1) + ".  " + categoria.getNombreCategoria() + ", Tipo: " + categoria.getTipoCategoria());
    }

    int opcion = Integer.parseInt(sc.nextLine());

    CategoriaGasto categoria;

    if ((opcion - 1) > _categorias.size()) {
        System.out.println("Opción Incorrecta");
        return;

    } else {
        categoria = _categorias.get(opcion - 1);
        IO.println("Seleccionaste la Categoria: " + categoria.getNombreCategoria() + ", Tipo: " + categoria.getTipoCategoria());

    }


    System.out.print("Descripción: ");
    String descripcion = sc.nextLine();

    int id = _movimientos.size() + 1;
    _movimientos.add(Movimiento.registrarMovimiento(id, tipo, monto, fecha, categoria, descripcion));
}

// Listar movimientos de un mes

public void listarMovimientosPorMes() {
    Scanner sc = new Scanner(System.in);

    System.out.print("Ingrese el año (YYYY): ");
    int anio = Integer.parseInt(sc.nextLine());

    if (anio < 1900 || anio > 3000) {
        IO.println("El año no es válido");
        return;
    }

    System.out.print("Ingrese el mes (1-12): ");
    int mes = Integer.parseInt(sc.nextLine());

    if (mes < 1 || mes > 12) {
        IO.println("El mes no es válido");
        return;
    }

    IO.println("Movimientos del mes " + mes + " del año " + anio + ":");

    boolean hayResultados = false;

    for (Movimiento mov : _movimientos) {
        LocalDate fecha = mov.getFecha();
        if (fecha.getMonthValue() == mes && fecha.getYear() == anio) {
            IO.println(mov.getCompleto());
            hayResultados = true;
        }
    }

    if (!hayResultados) {
        IO.println("No hay movimientos para ese mes/año.");
    }
}

private void configurarPresupuestoMensual() {
    Scanner sc = new Scanner(System.in);

    IO.println("Ingrese los valores para configurar el presupueto mensual");
    System.out.print("Ingrese el año (YYYY): ");
    int anio = Integer.parseInt(sc.nextLine());

    if (anio < 1900 || anio > 3000) {
        IO.println("El año no es válido");
        return;
    }

    System.out.print("Ingrese el mes (1-12): ");
    int mes = Integer.parseInt(sc.nextLine());

    if (mes < 1 || mes > 12) {
        IO.println("El mes no es válido");
        return;
    }


    IO.println("Trabajando en el presupuesto del mes " + mes + " del año " + anio + ":");


    boolean hayPresupuesto = false;

    for (int i = 0; i < _presupuestos.size(); i++) {
        PresupuestoMensual presupuestoMensual = _presupuestos.get(i);
        if (presupuestoMensual.getAnio() == anio && presupuestoMensual.getMes() == mes) {
            hayPresupuesto = true;
        }
    }

    if (hayPresupuesto) {
        IO.println("Ya existe un valor asignado para ese periodo. Revisar el presupuesto");
    } else {
        IO.println("¿Cual va a a ser presupuesto asignado?: ");
        double presupuesto = Double.parseDouble(sc.nextLine());
        _presupuestos.add(new PresupuestoMensual(anio, mes, presupuesto));
        IO.println("Se agrego al presupuesto mensual");
    }

}

private void menuPresupuestos() {
    IO.println("*********************************");
    IO.println("Menu Presupuestos");
    IO.println("*********************************");
    IO.println("");

    IO.println(" 1. para crear presupuesto para un mes");
    IO.println(" 2. para ver presupuestos creados");
    IO.println(" 3. para regresar a el menu principal");
    IO.println("");
    IO.println("Ingrese el número de la opción elegida: ");

    Scanner sc = new Scanner(System.in);

    int valor1 = sc.nextInt();

    if (valor1 == 1) {
        configurarPresupuestoMensual();

    } else if (valor1 == 2) {
        verPresupuestos();

    } else if (valor1 == 3) {
        menu();
    } else
        IO.println("Opcion no permitida");


}


private void verPresupuestos() {
    IO.println("*********************************");
    IO.println("Presupuestos Mensuales Creados");
    IO.println("*********************************");

    for (int i = 0; i < _presupuestos.size(); i++) {
        PresupuestoMensual presupuesto = _presupuestos.get(i);
        IO.println("Año: " + presupuesto.getAnio() + ", Mes: " + presupuesto.getMes() + ", Monto: " + presupuesto.getMontoTotal());
    }
}


private void crearResumenPorMes() {
    for (int i = 0; i < _movimientos.size(); i++) {
        Movimiento mov = _movimientos.get(i);

        boolean hayResumen = false;

        for (int j = 0; j < _resumenes.size(); j++) {
            ResumenMensual resumen = _resumenes.get(j);
            if (mov.getFecha().getMonthValue() == resumen.getMes() && mov.getFecha().getYear() == resumen.getAnio()) {
                hayResumen = true;
                if (mov.getTipo().equals("Ingreso")) {
                    resumen.agregarIngreso(mov.getMonto());
                } else
                    resumen.agregarGasto(mov.getMonto());
                resumen.actualizarSaldo();
            }
        }
        if (!hayResumen) {
            double totalIngreso = 0;
            double totalGasto = 0;
            double totalSaldo = 0;
            double totalPresupuesto = 0;

            if (mov.getTipo().equals("Ingreso")) {
                // resumen.agregarIngreso(mov.getMonto());
                totalIngreso = mov.getMonto();
            } else
                // resumen.agregarGasto(mov.getMonto());
                totalGasto = mov.getMonto();
            totalSaldo = totalIngreso - totalGasto;
            for (int j = 0; j < _presupuestos.size(); j++) {
                PresupuestoMensual presupuestoMensual = _presupuestos.get(j);
                if (presupuestoMensual.getAnio() == mov.getFecha().getYear() && presupuestoMensual.getMes() == mov.getFecha().getMonthValue()) {
                    totalPresupuesto = presupuestoMensual.getMontoTotal();
                }
            }

            String advertencia = "";

            if (totalGasto > totalPresupuesto) {
                advertencia = "Importante: El gasto ha superado el total del presupuesto asignado!";
            }

            ResumenMensual resumen = new ResumenMensual(mov.getFecha().getYear(), mov.getFecha().getMonthValue(), totalIngreso, totalGasto, totalSaldo, totalPresupuesto, advertencia);
            _resumenes.add(resumen);
        }
    }


    for (int i = 0; i < _resumenes.size(); i++) {
        ResumenMensual resumen = _resumenes.get(i);
        resumen.obtenerDetalleResumen();
    }
}

private void llenarInformacion() {
    // Categorías base
    CategoriaGasto categoria1 = new CategoriaGasto("GASOLINA", "Fijo");
    _categorias.add(categoria1);

    CategoriaGasto categoria2 = new CategoriaGasto("COMIDA", "Variable");
    _categorias.add(categoria2);

    CategoriaGasto categoria3 = new CategoriaGasto("GIMNASIO", "Fijo");
    _categorias.add(categoria3);

    // Más categorías
    CategoriaGasto categoria4 = new CategoriaGasto("ALQUILER", "Fijo");
    _categorias.add(categoria4);

    CategoriaGasto categoria5 = new CategoriaGasto("ENTRETENIMIENTO", "Variable");
    _categorias.add(categoria5);

    CategoriaGasto categoria6 = new CategoriaGasto("SERVICIOS PÚBLICOS", "Fijo");
    _categorias.add(categoria6);

    CategoriaGasto categoria7 = new CategoriaGasto("TRANSPORTE", "Variable");
    _categorias.add(categoria7);


    // Movimientos 2025 (diciembre ya tenías)
    _movimientos.add(new Movimiento(1, "Gasto", 4000, LocalDate.parse("2025-12-20"), categoria1, "Gasolina moto"));
    _movimientos.add(new Movimiento(2, "Gasto", 8000, LocalDate.parse("2025-12-18"), categoria2, "Cena con amigos"));
    _movimientos.add(new Movimiento(3, "Gasto", 6000, LocalDate.parse("2025-12-14"), categoria2, "Almuerzo rápido"));
    _movimientos.add(new Movimiento(4, "Ingreso", 14000, LocalDate.parse("2025-12-12"), categoria3, "Devolución Membresía"));
    _movimientos.add(new Movimiento(5, "Ingreso", 11000, LocalDate.parse("2025-12-11"), categoria3, "Reintegro gimnasio"));

    // Movimientos 2025 otros meses
    _movimientos.add(new Movimiento(6, "Gasto", 25000, LocalDate.parse("2025-11-05"), categoria4, "Alquiler noviembre"));
    _movimientos.add(new Movimiento(7, "Gasto", 9000, LocalDate.parse("2025-11-01"), categoria5, "Cine y snacks"));
    _movimientos.add(new Movimiento(8, "Gasto", 5000, LocalDate.parse("2025-10-02"), categoria6, "Factura energía"));
    _movimientos.add(new Movimiento(9, "Ingreso", 35000, LocalDate.parse("2025-10-01"), categoria4, "Pago arriendo recibido"));

    // Movimientos 2024
    _movimientos.add(new Movimiento(10, "Gasto", 3200, LocalDate.parse("2024-03-15"), categoria1, "Gasolina viaje corto"));
    _movimientos.add(new Movimiento(11, "Gasto", 12000, LocalDate.parse("2024-03-09"), categoria2, "Mercado quincenal"));
    _movimientos.add(new Movimiento(12, "Gasto", 18000, LocalDate.parse("2024-01-05"), categoria4, "Alquiler enero"));
    _movimientos.add(new Movimiento(13, "Ingreso", 40000, LocalDate.parse("2024-01-01"), categoria4, "Salario enero"));

    // Movimientos 2023
    _movimientos.add(new Movimiento(14, "Gasto", 7000, LocalDate.parse("2023-06-16"), categoria7, "Transporte urbano"));
    _movimientos.add(new Movimiento(15, "Gasto", 15000, LocalDate.parse("2023-06-12"), categoria5, "Concierto local"));
    _movimientos.add(new Movimiento(16, "Ingreso", 42000, LocalDate.parse("2023-06-01"), categoria6, "Proyecto freelance"));

    // Presupuestos mensuales
    _presupuestos.add(new PresupuestoMensual(2025, 12, 11000));
    _presupuestos.add(new PresupuestoMensual(2025, 11, 24000));
    _presupuestos.add(new PresupuestoMensual(2025, 10, 30000));
    _presupuestos.add(new PresupuestoMensual(2024, 3, 20000));
    _presupuestos.add(new PresupuestoMensual(2024, 1, 25000));
    _presupuestos.add(new PresupuestoMensual(2023, 6, 18000));

    IO.println("Bases de datos de prueba cargadas exitosamente");
}

private void mostrarGastosVsPresupuestos() {
    for (int j = 0; j < _resumenes.size(); j++) {
        ResumenMensual resumen = _resumenes.get(j);
        IO.println("Año: " + resumen.getAnio() + ", Mes: " + resumen.getMes());
        IO.println("Los Gastos fueron: $" + resumen.getTotalGastos() + " y el presupuesto era: $" + resumen.getPresupuesoMensual());
        IO.println(resumen.getAdvertencia());
        IO.println("------------------------------------------");
        IO.println("");
    }
}