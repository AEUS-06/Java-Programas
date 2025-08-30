public class Equilatero extends Triangulo {

    @Override//sobreescribe el metodo
    public double getCalcularPerimetro() {
        return 3 * tamañoLados;
    }

    @Override
    public double getCalcularArea() {
        return (base*altura)/2;
    }
}
