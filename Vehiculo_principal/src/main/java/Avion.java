//subclase

public class Avion extends VehiculoAereo {
    private int numeroMotores;
    //constructor
    public Avion(String marca, String modelo, int año, String color, double precio, int altitudMaxima, int numeroMotores) {
        super(marca, modelo, año, color, precio, altitudMaxima);
        this.numeroMotores = numeroMotores;
    }

    //Sobreescritura del metodo
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Numero de Motores: " + numeroMotores);
    }
}
