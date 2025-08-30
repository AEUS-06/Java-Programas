import java.util.Scanner;
import java.util.InputMismatchException;

public class Triangulo extends Figura2d {
    public double medida1;
    public double medida2;
    public double medida3;

    public void pedirMedidas() {
        Scanner teclado = new Scanner(System.in);
        boolean latrue = false;

        while (!latrue) {
            try {
                // mostrar mensaje y lectura de datos
                System.out.println("Dame la medida del lado 1: ");
                medida1 = teclado.nextDouble();
                System.out.println("Dame la medida del lado 2: ");
                medida2 = teclado.nextDouble();
                System.out.println("Dame la medida del lado 3: ");
                medida3 = teclado.nextDouble();
                latrue = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor ingresa un numero valido.");
                teclado.next(); // Limpiar el buffer del scanner
            }
        }
    }
}
