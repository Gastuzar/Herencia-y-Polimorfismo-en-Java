
package tp7.CuartoEj;


public class Animal {
    protected String especie;

    public Animal(String especie) {
        this.especie = especie;
    }

    // Método que será sobrescrito en las subclases
    public void hacerSonido() {
        System.out.println("El " + especie + " hace un sonido genérico.");
    }
    
    // Método para describir el animal
    public void describirAnimal() {
        System.out.print("Especie: " + especie + " -> ");
    }
}
