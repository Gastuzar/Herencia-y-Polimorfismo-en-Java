package tp7.TercerEj;

import java.util.ArrayList;

public class Main3 {
    public static void main(String[] args) {

        //Llista de empleados (Upcasting implícito)
        ArrayList<Empleado> nomina = new ArrayList<>();
        nomina.add(new EmpleadoPlanta("Gaston Zarate", "P001", 3000.0, 500.0));
        nomina.add(new EmpleadoTemporal("Facundo Cejas", "T005", 160, 15.0));
        nomina.add(new EmpleadoPlanta("Carlos Avalo", "P002", 4500.0, 750.0));
        nomina.add(new EmpleadoTemporal("Maria Candelaria", "T008", 80, 20.0));

        double totalNomina = 0;

        //Invoca calcularSueldo() polimórficamente y usar instanceof para clasificar.
        for (Empleado emp : nomina) {
            double sueldo = emp.calcularSueldo();
            totalNomina += sueldo;

            String clasificacion = "";

            // Usar 'instanceof' para clasificar
            if (emp instanceof EmpleadoPlanta) {
                // Downcasting
                EmpleadoPlanta ep = (EmpleadoPlanta) emp;
                clasificacion = "Tipo: Planta / Bono: $" + ep.getBono();

            } else if (emp instanceof EmpleadoTemporal) {
                // Downcasting
                EmpleadoTemporal et = (EmpleadoTemporal) emp;
                clasificacion = "Tipo: Temporal / Horas: " + et.getHorasTrabajadas();
            }

            System.out.printf("%s / Sueldo: $%.2f / \n", emp.getInfo(), sueldo, clasificacion);
        }

        System.out.printf("Costo Total de Nomina: $%.2f\n", totalNomina);
    }
}