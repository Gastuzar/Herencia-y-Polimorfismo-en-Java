
package tp7.PrimerEj;

public class Tp7 {


    public static void main(String[] args) {
       //instancio un nuevo auto
        Auto nuevoAuto = new Auto("A4", "Audi", 5);
        //muestro su info. En este tp uso herencia y sobreescritura
        nuevoAuto.mostrarInfo();
    }
}
