import java.util.Scanner;

public class Calculadora2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char continuar;

        do {//bucle para todo el menu
            boolean exito = false;

            while (!exito) {//bucle por si entra al cath
                try {//para manejar errores
                    //enviar mensajes al usuario
                    System.out.print("Introduce el primer numero: ");
                    int num1 = scanner.nextInt();

                    System.out.print("Introduce el segundo numero: ");
                    int num2 = scanner.nextInt();

                    System.out.print("Elige una operacion (+, -, *, /): ");
                    char operacion = scanner.next().charAt(0);

                    Operacion op;
                    switch (operacion) {//menu
                        case '+':
                            op = new Suma();
                            break;
                        case '-':
                            op = new Resta();
                            break;
                        case '*':
                            op = new Multiplicacion();
                            break;
                        case '/':
                            op = new Division();
                            break;
                        default:
                            throw new IllegalArgumentException("Operación no válida: " + operacion);
                    }
                    //impresion del resultado
                    int resultado = op.calcular(num1, num2);
                    System.out.println("El resultado es: " + resultado);
                    exito = true;
                    //manejo de errores
                } catch (ArithmeticException e) {
                    System.out.println("Error aritmetico: " + e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("Ocurrio un error inesperado: " + e.getMessage());
                }
            }
            //preguntar al usuario si quiere continuar
            System.out.print("Quieres realizar otra operacion? (s/n): ");
            continuar = scanner.next().charAt(0);
        } while (continuar == 's' || continuar == 'S');

        scanner.close();
    }
}
