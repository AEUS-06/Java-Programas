import java.io.*;
import java.util.Scanner;

public class GestionArchivos {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el nombre del archivo a crear: ");
        String nombrea = scanner.nextLine();

        try {
            // Crear el archivo
            File archivo = new File(nombrea);
            if (archivo.createNewFile()) {
                System.out.println("Archivo creado: " + archivo.getName());
            } else {
                System.out.println("El archivo ya existe");
            }

            //Excribirlo
            System.out.print("Ingrese el contenido para escribir en el archivo: ");
            String contenido = scanner.nextLine();

            //Escribir en el archivo
            FileWriter escritor = new FileWriter(nombrea);
            escritor.write(contenido);
            escritor.close();
            System.out.println("Escritura completada");

            //leer el archivo
            System.out.println("Contenido del archivo:");
            BufferedReader lector = new BufferedReader(new FileReader(nombrea));
            String linea;
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea);
            }
            lector.close();

            //Nuevo nombre
            System.out.print("Ingrese el nuevo nombre para renombrar el archivo: ");
            String nuevoNombre = scanner.nextLine();
            File archivoRenombrado = new File(nuevoNombre);
            if (archivo.renameTo(archivoRenombrado)) {
                System.out.println("Archivo renombrado a: " + archivoRenombrado.getName());
            } else {
                System.out.println("No se pudo renombrar el archivo");
            }

            // Borrar el archivo
            /*if (archivoRenombrado.delete()) {
                System.out.println("Archivo borrado: " + archivoRenombrado.getName());
            } else {
                System.out.println("No se pudo borrar el archivo");
            }*/

        } catch (IOException e) {
            System.out.println("Ocurrió un error");
            e.printStackTrace();
        }

        scanner.close();
    }
}
