
package tp7.SegundoEj;

public class Main2 {
    public static void main(String[] args) {
        Figura[] figuras = new Figura[3];

        figuras[0] = new Circulo(5.0);
        figuras[1] = new Rectangulo(4.0, 6.0);
        figuras[2] = new Circulo(2.5);

        for(Figura figura : figuras){
            double area = figura.calcularArea();

            System.out.printf("%s: Area = %.2f\n", figura.getNombre(), area);

        }
    }
}
