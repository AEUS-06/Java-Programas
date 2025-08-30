//subclase-superclase

public class VehiculoAereo extends Vehiculo {
    protected int altitudMaxima;

    public VehiculoAereo(String marca, String modelo, int año, String color, double precio, int altitudMaxima) {
        super(marca, modelo, año, color, precio);
        this.altitudMaxima = altitudMaxima;
    }

    //sobrecarga del metodo
    public void arrancar(boolean conControlTrafico) {
        if (conControlTrafico) {
            System.out.println(marca + " " + modelo + " esta arrancando con control aereo.");
        } else {
            super.arrancar();
        }
    }

    //sobreescritura del meetodo
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Altitud Maxima: " + altitudMaxima + " metros");
    }
}
