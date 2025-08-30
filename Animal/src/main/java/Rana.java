public class Rana extends Anfibio {
    private boolean puedeSaltar;

    public Rana(String nombre, int tamaño, int edad, boolean puedeRespirarAgua, boolean puedeSaltar) {
        super(nombre, tamaño, edad, puedeRespirarAgua);
        this.puedeSaltar = puedeSaltar;
    }

    public void croar() {
        System.out.println(nombre + " está croando.");
    }

    @Override
    public void cambiarAmbiente() {
        System.out.println(nombre + " está " + (puedeSaltar ? "saltando" : "caminando") + " entre agua y tierra.");
    }
}