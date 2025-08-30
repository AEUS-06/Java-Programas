//subclase

public class Helicoptero extends VehiculoAereo {
    private int numeroHelices;

    public Helicoptero(String marca, String modelo, int año, String color, double precio, int altitudMaxima, int numeroHelices) {
        super(marca, modelo, año, color, precio, altitudMaxima);
        this.numeroHelices = numeroHelices;
    }

    //Sobreeescritura del metodo
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Numero de Helices: " + numeroHelices);
    }
}

