public class Isosceles extends Triangulo {

    @Override//sobrescribe el metodo
    public double getCalcularPerimetro() {
        return 2 * tamañoLados + base; //tiene 2 lados iguales y uno desigual
    }

    @Override
    public double getCalcularArea() {
        return (base * altura) / 2;
    }
}
