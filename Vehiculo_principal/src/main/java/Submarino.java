//subclase

public class Submarino extends VehiculoMaritimo {
    private int profundidadMaxima;
    //Constructor
    public Submarino(String marca, String modelo, int año, String color, double precio, double desplazamiento, int profundidadMaxima) {
        super(marca, modelo, año, color, precio, desplazamiento);
        this.profundidadMaxima = profundidadMaxima;
    }

    //Sobreestcritura del metoodo
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Profundidad maxima: " + profundidadMaxima + " metros");
    }
}
