package tp7.SegundoEj;

 public class Circulo extends Figura{
    private final double radio;

     public Circulo( double radio) {
         super("Circulo");
         this.radio = radio;
     }

     @Override
     public double calcularArea(){
         double pi = 3.14;
        return  pi*this.radio*this.radio;
     }

}