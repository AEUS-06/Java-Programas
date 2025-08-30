public class Aguila extends Aereo {
    private double envergadura;

    public Aguila(String nombre, int tamaño, int edad, int alturaMaxima, double envergadura) {
        super(nombre, tamaño, edad, alturaMaxima);
        this.envergadura = envergadura;
    }

    public void verDesdeAltura() {
        System.out.println(nombre + " está viendo desde " + alturaMaxima + " metros.");
    }

    @Override
    public void volar() {
        System.out.println(nombre + " está volando con sus alas de " + envergadura + " metros.");
    }
}