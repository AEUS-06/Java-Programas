//Libreria para ingreasr datos
import java.util.Scanner;

public class Excepciones {

    public static void main(String[] args) {
        
        int numero;
        int num;
        boolean operacion;
        //execpciones con try y catch
        //excepciones propias
        do{//bucle para que se repita si el cath da un eror 
        
        try {//l que se hace
            
            operacion = false;//si se realiza la operacion es verdadero
            
            Scanner teclado = new Scanner(System.in);
            System.out.println("Ingresa un numero entero: ");
            numero = teclado.nextInt();
        
            num=numero*numero;
        
            System.out.println("el resultado es: "+num);
        }
        
        catch (Exception e) {//lo que se hace si hay un error para no detener el programa
            
            operacion = true;//si es falso y da error se cicla
            
            System.err.println("error, debes ingresar un numero entero");
        }
        
        }while (operacion);

    }
}
