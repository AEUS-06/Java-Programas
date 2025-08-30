public class Caballo extends Viviparo {
    private int velocidad;

    public Caballo(String nombre, int tamaño, int edad, int tiempoGestacion, int velocidad) {
        super(nombre, tamaño, edad, tiempoGestacion);
        this.velocidad = velocidad;
    }

    public void relinchar() {
        System.out.println(nombre + " está relinchando.");
    }

    @Override
    public void desplazarse() {
        System.out.println(nombre + " está galopando a " + velocidad + " km/h.");
    }
}