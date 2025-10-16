
package tp7.CuartoEj;


public class Gato extends Animal {
    public Gato() {
        super("Gato");
    }

    @Override
    public void hacerSonido() {
        System.out.println("Miau - Miau");
    }
}
