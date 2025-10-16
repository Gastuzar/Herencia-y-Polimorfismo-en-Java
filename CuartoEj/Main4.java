package tp7.CuartoEj;

import java.util.ArrayList;

public class Main4 {
    public static void main(String[] args) {
        
        // (Polimorfismo / Upcasting)
        ArrayList<Animal> granja = new ArrayList<>();
        granja.add(new Perro());
        granja.add(new Gato());
        granja.add(new Vaca());
        granja.add(new Perro());

        // Muestra sonidos con polimorfismo
        for (Animal animal : granja) {
            animal.describirAnimal();
            animal.hacerSonido(); 
        }
    }
}
