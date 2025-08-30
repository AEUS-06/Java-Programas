//LIBRERIA DEL SCANNER
import java.util.Scanner;

public class ExamenPracticoU2 {
    public static void main(String[] args) {
        //INICIALIZACION DEL SCANNER
        Scanner teclado = new Scanner(System.in);
        
        //variables para el scanner
        String nom;
        String ap;
        int gr;
        
        //guardar datos de nombre
        System.out.println("Dame tu nombre: ");
        nom=teclado.next();
        
        //guardar datos de apellidos
        System.out.println("Dame tu apellido: ");
        ap=teclado.next();
        
        //guardar datos de grupo
        System.out.println("Dame tu grupo: ");
        gr=teclado.nextInt();
        
        //objetos creados
        DatosEstudiante yo = new DatosEstudiante(nom, ap, gr);
        DatosEstudiante e2 = new DatosEstudiante(nom, ap, gr);
        
        //DATOS DE PRUEBA YO
        yo.Verdatos();
        
        yo.setDatos("Axel");
        yo.setApellido("Urbina");
        yo.setDatos(101);
        
        //UTILIZANDO EL METODO GET PARA MOSTRAR EL NOMBRE
        System.out.println("nombre; " + e2.getnombre());
        System.out.println("nombre; " + e2.getapellido());
        System.out.println("nombre; " + e2.getgrupo());
        
        
        
    }
}
