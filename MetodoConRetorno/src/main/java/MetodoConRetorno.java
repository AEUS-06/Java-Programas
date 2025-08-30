import java.util.Scanner;

public class MetodoConRetorno {

    public static void main(String[] args) {
        
        //PARA PEDIR AL USUARIO
        Scanner teclado=new Scanner(System.in);
        int numero;
        System.out.println("ingrsa un numero entero: ");
        numero=teclado.nextInt();
        
        int numero2;
        System.out.println("Dame un numero entero: ");
        numero2=teclado.nextInt();
        
        int resultado;
        
        //OBJETO
        Metodos suma = new Metodos();
        Metodos resta = new Metodos();
        Multiplicacion multiplicacion = new Multiplicacion();
        Division division = new Division();
        
        //UTILIZANDO EL OBJETO PARA PASAR PARAMETROS
        resultado=suma.suma(numero, numero2);
        System.out.println("La suma es: "+resultado);
        
        //UTILIZANDO EL OBJETO PARA PASAR PARAMETROS
        resultado=resta.resta(numero, numero2);
        System.out.println("La resta es: "+resultado);
        
        resultado=multiplicacion.multiplicacion(numero, numero2);
        System.out.println("La multiplicacion es: "+resultado);
        
        resultado=division.division(numero, numero2);
        System.out.println("La division es: "+resultado);
    }
}
