package tp7.PrimerEj;

public class Vehiculo {
    private String marca;
    private String modelo;

    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
    }

    public Vehiculo(String modelo, String marca) {
        this.modelo = modelo;
        this.marca = marca;
    }

    public String getModelo() { return modelo; }

    public String getMarca() {  return marca; }


}
