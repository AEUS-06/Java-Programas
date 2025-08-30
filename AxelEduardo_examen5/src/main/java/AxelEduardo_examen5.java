import java.util.Scanner;

public class AxelEduardo_examen5 {
    
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        
        double n;
        int posicion;
        String cadena;
        double[] valores = {10, 9, -8, 7.5, 6, -5, 7.6, 3.0, -30.4, 105.2};
        
        System.out.println("Contenido del array antes de modificar: ");
        for (int i = 0; i < valores.length; i++) {
            System.out.printf("%.2f ", valores[i]);
        }
        
        while (true) {
            try {
                System.out.print("\n\nIntroduce la posicion del array a modificar (0-9): ");
                cadena = sc.nextLine();
                posicion = Integer.parseInt(cadena);

                //determinar el limite de el numero de las pociciones 
                if (posicion < 0 || posicion >= valores.length) {
                    System.out.println("Posicion no aceptada, debe estar entre 0 y 9");
                    continue;
                }

                System.out.print("Introduce el nuevo valor de la posicion " + posicion + ": ");
                n = sc.nextDouble();

                //rango permitido
                if (n < -1000 || n > 1000) {
                    System.out.println("Valor invalido. Debe estar entre -1000 y 1000.");
                    sc.nextLine(); 
                    continue;
                }

                valores[posicion] = n;
                System.out.println("\nPosicion a modificar: " + posicion);
                System.out.println("Nuevo valor: " + n);
                break;

            } catch (NumberFormatException e) {
                System.out.println("Error, tienes que poner un numero");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: posicion fuera de rango.");
            }catch (Exception e) {
                System.out.println("Error, no es valido");
                sc.nextLine(); 
            }
        }
        
        System.out.println("\nContenido del array modificado: ");
        for (int i = 0; i < valores.length; i++) {
            System.out.printf("%.2f ", valores[i]);
        }
    }
}
