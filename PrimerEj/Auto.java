
package tp7.PrimerEj;

public class Auto extends Vehiculo{
    private int cantidadPuertas;

    //Con super() inicializo atributos de la clase base
    public Auto(String marca, String modelo, int cantidadPuertas) {
        super(marca, modelo); // Llama al constructor de Vehiculo
        this.cantidadPuertas = cantidadPuertas;
    }

    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Tipo: Auto");
        System.out.println("Cantidad de Puertas: " + cantidadPuertas);
    }
}