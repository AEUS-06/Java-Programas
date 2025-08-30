import java.util.Scanner;

public class Assert1 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        System.out.print("Escribe un numero entre 0 y 10: ");
        int numero = entrada.nextInt();
        
        //asegura que el valor sea >= 0 y <= 10
        assert (numero >= 0 && numero <= 10) : "numero incorrecto: " + numero;
        
        System.out.printf("Usted escribio %d%n", numero);
    }
}

