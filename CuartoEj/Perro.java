
package tp7.CuartoEj;


public class Perro extends Animal {
    public Perro() {
        super("Perro"); // Inicializa la especie
    }

    @Override
    public void hacerSonido() {
        System.out.println("Guau - Guau");
    }
}
