import javax.swing.JOptionPane;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ExamenU6 {

    public static void main(String[] args) {
        try {
            //pedir el nombre del archivo
            String nombrear = JOptionPane.showInputDialog("Ingrese el nombre del archivo");
            String ruta = "C:\\Users\\axedu\\Documents\\NetBeansProjects\\ExamenU6\\" + nombrear;

            //crear el archivo
            File archivo = new File(ruta);
            if (!archivo.createNewFile()) {
                throw new IOException("El archivo ya existe.");
            }
            JOptionPane.showMessageDialog(null, "Archivo creado: " + ruta);

            //escribir en el archivo
            String frase = JOptionPane.showInputDialog("Escriba una frase para guardar en el archivo:");
            FileWriter escribir = new FileWriter(archivo);
            escribir.write(frase);
            escribir.close();

            //modificar el archivo
            String Nfrase = JOptionPane.showInputDialog("Ingrese una nueva frase para modificar el archivo:");
            escribir = new FileWriter(archivo);
            escribir.write(Nfrase);
            escribir.close();

            //datos del archivo
            boolean vEscribir = archivo.canWrite();
            boolean vLeer = archivo.canRead();
            long vtamaño = archivo.length();

            //imprimir datos del archivo
            String fileInfo = "Nombre del archivo: " + nombrear + "\n" +
                              "Ruta: " + ruta + "\n" +
                              "¿Se puede escribir?: " + vEscribir + "\n" +
                              "¿Se puede leer?: " + vLeer + "\n" +
                              "Tamaño del archivo: " + vtamaño;
            JOptionPane.showMessageDialog(null, fileInfo);

            //eliminar el archivo
            int confirmDelete = JOptionPane.showConfirmDialog(null, "¿Desea eliminar el archivo?");
            if (confirmDelete == JOptionPane.YES_OPTION) {
                if (!archivo.delete()) {
                    throw new IOException("No se pudo eliminar el archivo.");
                }
                JOptionPane.showMessageDialog(null, "Archivo eliminado.");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Ocurrió un error: " + e.getMessage());
        }
    }
}
