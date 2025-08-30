import java.util.Scanner;
import java.util.InputMismatchException;

public class Principal{
    //para la creación de la clase main para que al momento de ejecutar sea ahí
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        //boolean n;
        //creación de la sintaxis do para que el usuario decida a qué hora quiere que cierre el código
        do{
            //lista de opciones para que el usuario vea y elija
            System.out.println("--- Menu de Figuras ---");
            System.out.println("1. Circulo");
            System.out.println("2. Rectangulo");
            System.out.println("3. Cuadrado");
            System.out.println("4. Triangulo Equilatero");
            System.out.println("5. Triangulo Isosceles");
            System.out.println("6. Triangulo Escaleno");
            System.out.println("7. Salir");
            System.out.print("Elige una opcion: ");
            
            try {
                //la variable de lectura para que sea una opción
                opcion = scanner.nextInt();
                
                switch (opcion) {
                    case 1:
                        try {
                            //creación del objeto circulo con la clase Circulo para que podamos llamar los métodos y variables 
                            Circulo circulo = new Circulo();
                            System.out.print("Introduce el radio del circulo: ");
                            circulo.radio = scanner.nextDouble();
                            //mostramos el mensaje y con el objeto mandamos los métodos get y set para mostrar las variables 
                            System.out.println("Perimetro: " + circulo.getCalcularPerimetro());
                            System.out.println("Area: " + circulo.getCalcularArea());
                        } catch (InputMismatchException e) {
                            System.out.println("Error: Por favor ingresa un número válido.");
                            scanner.next(); 
                        }
                        break;


                    case 2:
                        //creación del objeto rectangulo con la clase Rectangulo para que podamos llamar los métodos y variables 
                        Rectangulo rectangulo = new Rectangulo();
                        rectangulo.pedirMedidas();
                        //mostramos el mensaje y con el objeto mandamos los métodos get y set para mostrar las variables 
                        System.out.println("Perimetro: " + rectangulo.getCalcularPerimetro());
                        System.out.println("Area: " + rectangulo.getCalcularArea());
                        break;

                    case 3:
                        try {
                            //creación del objeto cuadrado con la clase Cuadrado para que podamos llamar los métodos y variables
                            Cuadrado cuadrado = new Cuadrado();
                            System.out.print("Introduce la medida de un lado del cuadrado: ");
                            cuadrado.tamañoLados = scanner.nextDouble();
                            //mostramos el mensaje y con el objeto mandamos los métodos get y set para mostrar las variables 
                            System.out.println("Perimetro: " + cuadrado.getCalcularPerimetro());
                            System.out.println("Area: " + cuadrado.getCalcularArea());
                        } catch (InputMismatchException e) {
                            System.out.println("Error: Por favor ingresa un número válido.");
                            scanner.next(); 
                        }
                        break;


                    case 4:
                        //creación del objeto equilatero con la clase Equilatero para que podamos llamar los métodos y variables
                        Equilatero equilatero = new Equilatero();
                        System.out.print("Introduce la medida de un lado del triangulo equilatero: ");
                        equilatero.tamañoLados = scanner.nextDouble();
                        System.out.print("Introduce la altura del triangulo equilatero: ");
                        equilatero.altura = scanner.nextDouble();
                        //mostramos el mensaje y con el objeto mandamos los métodos get y set para mostrar las variables 
                        System.out.println("Perimetro: " + equilatero.getCalcularPerimetro());
                        System.out.println("Area: " + equilatero.getCalcularArea());
                        break;

                    case 5:
                        try {
                            //creación del objeto isosceles con la clase Isosceles para que podamos llamar los métodos y variables
                            Isosceles isosceles = new Isosceles();
                            System.out.print("Introduce la medida de los dos lados iguales: ");
                            isosceles.tamañoLados = scanner.nextDouble();
                            System.out.print("Introduce la base del triangulo isosceles: ");
                            isosceles.base = scanner.nextDouble();
                            System.out.print("Introduce la altura del triangulo isosceles: ");
                            isosceles.altura = scanner.nextDouble();
                            System.out.println("Perimetro: " + isosceles.getCalcularPerimetro());
                            System.out.println("Area: " + isosceles.getCalcularArea());
                        } catch (InputMismatchException e) {
                            System.out.println("Error: Por favor ingresa un número válido.");
                            scanner.next(); // Limpiar el buffer del scanner
                        }
                        break;


                    case 6:
                        //creación del objeto escaleno con la clase Escaleno para que podamos llamar los métodos y variables
                        Escaleno escaleno = new Escaleno();
                        escaleno.pedirMedidas();
                        System.out.println("Perimetro: " + escaleno.getCalcularPerimetro());
                        System.out.println("Area: " + escaleno.getCalcularArea());
                        break;

                    case 7:
                        System.out.println("Saliendo del programa");
                        break;

                    default:
                        System.out.println("Intenta de nuevo.");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor ingresa un numero valido.");
                scanner.next();
            }
            System.out.println();
        }while(true);
    }
}
