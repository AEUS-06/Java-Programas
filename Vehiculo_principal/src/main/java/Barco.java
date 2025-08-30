//subclase

public class Barco extends VehiculoMaritimo {
    private double longitud;
    //Constructor
    public Barco(String marca, String modelo, int año, String color, double precio, double desplazamiento, double longitud) {
        super(marca, modelo, año, color, precio, desplazamiento);
        this.longitud = longitud;
    }

    //sobreescritura del metodo
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Longitud: " + longitud + " metros");
    }
}
