package tp7.TercerEj;


public class EmpleadoPlanta extends Empleado {
    private double sueldoBaseMensual;
    private double bonoAntiguedad;

    public EmpleadoPlanta(String nombre, String id, double sueldoBase, double bono) {
        super(nombre, id); // Llama al constructor de Empleado
        this.sueldoBaseMensual = sueldoBase;
        this.bonoAntiguedad = bono;
    }

    @Override
    public double calcularSueldo() {
        // Sueldo fijo + bono
        return sueldoBaseMensual + bonoAntiguedad;
    }

    public double getBono() {
        return bonoAntiguedad;
    }
}