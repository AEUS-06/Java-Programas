public class Gato extends Viviparo {
    private String colorPelaje;

    public Gato(String nombre, int tamaño, int edad, int tiempoGestacion, String colorPelaje) {
        super(nombre, tamaño, edad, tiempoGestacion);
        this.colorPelaje = colorPelaje;
    }

    public void maullar() {
        System.out.println(nombre + " está maullando.");
    }

    @Override
    public void comer() {
        System.out.println(nombre + " está comiendo pescado.");
    }
}