public class Circulo extends Figura2d {

    @Override//sobreescribe el metodo
    public double getCalcularPerimetro() {
         //creacion de la operacion en el metodo
        return 2 * Math.PI * radio;
    }

    @Override
    public double getCalcularArea() {
         //creacion de la operacion en el metodo
        return Math.PI * Math.pow(radio, 2);
    }
}
