import java.util.Scanner;
import java.util.InputMismatchException;

public class Rectangulo extends Figura2d {
    public double medidaLado1;
    public double medidaLado2;
    
    public void pedirMedidas() {
        Scanner teclado = new Scanner(System.in);
        boolean nose  = false;

        while (!nose) {
            try {
                //mostrar mensaje y lectura de datos
                System.out.println("Dame la medida del lado 1: ");
                medidaLado1 = teclado.nextDouble();
                System.out.println("Dame la medida del lado 2: ");
                medidaLado2 = teclado.nextDouble();
                nose = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor ingresa un numero valido.");
                teclado.next(); 
            }
        }
    }

    @Override // sobrescribe el metodo
    public double getCalcularPerimetro() {
        return 2 * (medidaLado1 + medidaLado2);
    }

    @Override
    public double getCalcularArea() {
        return medidaLado1 * medidaLado2;
    }
}
