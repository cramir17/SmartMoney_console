# Smart Money  
Aplicación de consola para la gestión simple de ingresos, gastos, presupuestos y resúmenes financieros mensuales.

---

## 📌 Descripción
**Smart Money** es un proyecto educativo desarrollado para practicar lógica de programación en Java, manejo de clases, listas, fechas, validaciones y separación de responsabilidades.  
La aplicación permite registrar movimientos financieros (ingresos y gastos), clasificarlos por categoría, configurar presupuestos mensuales y generar resúmenes automáticos.

---

## ✨ Funcionalidades principales

### ✔ Gestión de Categorías  
- Crear nuevas categorías para los movimientos.  
- Definir si son **Fijo** o **Variable**.  
- Listado general de categorías registradas.

### ✔ Registro de Movimientos  
- Registrar ingresos o gastos.  
- Seleccionar la categoría desde una lista.  
- Ingresar fecha, monto y descripción.  
- Identificador autoincremental para cada movimiento.

### ✔ Consultas e Informes  
- Listar movimientos por **mes** y **año**.  
- Generar un resumen mensual con:  
  - Total de ingresos  
  - Total de gastos  
  - Saldo del periodo  
  - Presupuesto asociado

### ✔ Presupuesto Mensual  
- Configurar el presupuesto de un mes específico.  
- Evitar duplicados si el mes/año ya tiene uno asignado.  
- Comparar gastos vs presupuesto.

---

## 🧪 Base de datos ficticia (Opción 8)

En el menú principal, la **opción 8** permite cargar una *base de datos ficticia* que incluye:

- Varias categorías predefinidas  
- Movimientos de distintos meses y años  
- Presupuestos mensuales de ejemplo  

Esto facilita probar rápidamente todas las funcionalidades sin tener que ingresar datos manualmente.

---

## 🧑‍💻 Autor

**Carlos Horacio Ramírez Escobar**  
Consultor en tecnología, análisis de datos y proyectos.  
Creador del ecosistema **Smart Money**, enfocado en fortalecer bases sólidas de programación aplicada a finanzas personales.

---

## ▶ Ejecución del programa

Compilar:

```bash
javac Main.java
