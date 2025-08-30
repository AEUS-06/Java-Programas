//subclase

public class Auto extends VehiculoTerrestre {
    private int puertas;
    //constructor
    public Auto(String marca, String modelo, int año, String color, double precio, int numeroRuedas, int puertas) {
        super(marca, modelo, año, color, precio, numeroRuedas);
        this.puertas = puertas;
    }

    //sobreescritura del metodo
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Puertas: " + puertas);
    }
}
