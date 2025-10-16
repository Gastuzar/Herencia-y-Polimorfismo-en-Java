package tp7.TercerEj;

public abstract class Empleado {
    protected String nombre;
    protected String id;

    public Empleado(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
    }

    public String getInfo() {
        return "ID: " + id + ", Nombre: " + nombre;
    }

    public abstract double calcularSueldo();
}