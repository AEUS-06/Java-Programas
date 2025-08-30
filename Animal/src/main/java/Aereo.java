public class Aereo extends Animal {
    protected int alturaMaxima;

    public Aereo(String nombre, int tamaño, int edad, int alturaMaxima) {
        super(nombre, tamaño, edad);
        this.alturaMaxima = alturaMaxima;
    }

    public void volar() {
        System.out.println(nombre + " está volando hasta " + alturaMaxima + " metros.");
    }
}