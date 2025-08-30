/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author axedu
 */
public class Crucero  extends Barco{

    //anahi figueroa gonzalez 
    @Override
    public void navegar() {
        System.out.println("El Crucero transporta pasajeros en viajes de lujo.");
    }
//aqui se aplica la sobreescritura 
    @Override
    public void cargar(String tipoCarga) {
        System.out.println("Crucero abastecido con: " + tipoCarga);
    }
//evalua la clase principal 
    @Override
    public void alerta() {
        System.out.println("Crucero emite alerta: Evacuar a cubierta principal.");
    }
}




    
    

