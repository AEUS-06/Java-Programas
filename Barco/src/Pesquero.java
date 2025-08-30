/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author axedu
 */
public class Pesquero extends Barco{
    //pesquero hereda de barco 
    //significa que esta sobreescrito 
    @Override
    public void navegar() {
        System.out.println("El Pesquero navega para pescar en alta mar.");
    }
    //significa que esta sobreescrito 
    @Override
    public void cargar(String tipoCarga) {
        System.out.println("Pesquero almacena pescado: " + tipoCarga);
    }
    //significa que esta sobreescrito 
    @Override
    public void alerta() {
        System.out.println("Pesquero emite alerta: Marea alta detectada");
    }
}



   

    
    
   

