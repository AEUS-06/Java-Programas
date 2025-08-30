//subclase-superclase

public class VehiculoTerrestre extends Vehiculo {
    protected int numeroRuedas;
    //constructor
    public VehiculoTerrestre(String marca, String modelo, int año, String color, double precio, int numeroRuedas) {
        super(marca, modelo, año, color, precio);
        this.numeroRuedas = numeroRuedas;
    }

    //Sobrecarga del metodo
    public void arrancar(boolean conLuces) {
        if (conLuces) {
            System.out.println(marca + " " + modelo + " esta arrancando con las luces encendidas.");
        } else {
            super.arrancar();
        }
    }

    //sobreescritura del metodo
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Numero de Ruedas: " + numeroRuedas);
    }
}

