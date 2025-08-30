//subclase

public class Moto extends VehiculoTerrestre {
    private String tipo;
    //constructor
    public Moto(String marca, String modelo, int año, String color, double precio, int numeroRuedas, String tipo) {
        super(marca, modelo, año, color, precio, numeroRuedas);
        this.tipo = tipo;
    }

    //sobrecarga del metodo
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tipo de Moto: " + tipo);
    }
}
