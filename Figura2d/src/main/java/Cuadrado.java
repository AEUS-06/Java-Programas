public class Cuadrado extends Figura2d {

    @Override//sobrescribe el metodo
    public double getCalcularPerimetro() {
       //creacion de la operacion en el metodo
        return 4 * tamañoLados;
    }

    @Override
    public double getCalcularArea() {
          //creacion de la operacion en el metodo
        return tamañoLados * tamañoLados;
    }
}
