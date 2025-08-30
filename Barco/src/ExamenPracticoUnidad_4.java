/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author axedu
 */
public class ExamenPracticoUnidad_4 {
    //anahi figueroa 

    public static void main(String[] args) {
        // Instanciación polimórfismo
        Barco[] barcos = {
            new Carguero(),
            new Pesquero(),
            new Velero(),
            new Crucero()
        };
          // polimorfismo en barco
        System.out.println("demostracion de Polimorfismo ");
        for (Barco b : barcos) {
            b.navegar();
        }
         //para que pararezca sobrecarga de velero 
        System.out.println("Metodos con Sobrecarga ");
        Velero v = new Velero();
        v.detener();
        v.detener(10);
        v.detener("Revisión de velas");
      //sobreescritura
        System.out.println("Metodos con Sobrescritura ");
        barcos[1].alerta(); // Pesquerso
        barcos[3].alerta(); // Crucero

        System.out.println(" Metodo cargar() con Sobrescritura y Parámetro");
        barcos[0].cargar("contenedores");
        barcos[2].cargar("provisiones");
    }
}


   
   
    
    
    

