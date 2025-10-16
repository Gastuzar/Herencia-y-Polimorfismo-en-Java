package tp7.TercerEj;

public class EmpleadoTemporal extends Empleado {
    private int horasTrabajadas;
    private double tarifaPorHora;

    public EmpleadoTemporal(String nombre, String id, int horas, double tarifa) {
        super(nombre, id); // Llama al constructor de Empleado
        this.horasTrabajadas = horas;
        this.tarifaPorHora = tarifa;
    }


    @Override
    public double calcularSueldo() {
        // Sueldo por horas trabajadas
        return horasTrabajadas * tarifaPorHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }
}