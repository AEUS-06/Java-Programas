/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author axedu
 */
public class Velero  extends Barco{
//clase velero hereda de barco
    //significa que esta sobreescrito 
    @Override
    public void navegar() {
        System.out.println("El Velero navega impulsado por el viento.");
    }
    //significa que esta sobreescrito 
    @Override
    public void cargar(String tipoCarga) {
        System.out.println("Velero almacena provisiones: " + tipoCarga);
    }
    //significa que esta sobreescrito 
    @Override
    public void alerta() {
        System.out.println("Velero emite alerta: Cambio de direccioon del viento.");
    }
}





    
    

