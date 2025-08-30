public class Escaleno extends Triangulo {

    @Override//sobres cribe el metodo
    public double getCalcularPerimetro() {
        return medida1 + medida2 + medida3; 
    }

    @Override
    public double getCalcularArea() {
        double s = getCalcularPerimetro() / 2;// Semiperímetro
        //formula de heron A=raiz de(s(s−a)(s−b)(s−c)), s=semiperimetro, las demas letras son medidas lados 
        return Math.sqrt(s * (s - medida1) * (s - medida2) * (s - medida3));
    }
}
