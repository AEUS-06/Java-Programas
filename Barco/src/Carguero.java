/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author axedu
 */
public class Carguero extends Barco{
    //carguero hereda de barco
    //significa que esta sobreescrito 
    @Override
    public void navegar() {
        System.out.println("El Carguero transporta contenedores pesados.");
    }
   //expplica donde se encuentra la interface 
    @Override
    public void cargar(String tipoCarga) {
        System.out.println("Carguero cargando: " + tipoCarga);
    }

    @Override
    public void alerta() {
        System.out.println("Carguero emite alerta: Precaucion con la carga.");
    }
}


 


    
    

