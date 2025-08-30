public class Mamut extends Extinto {
    private int tamañoColmillos;

    public Mamut(String nombre, int tamaño, int edad, int añoExtincion, int tamañoColmillos) {
        super(nombre, tamaño, edad, añoExtincion);
        this.tamañoColmillos = tamañoColmillos;
    }

    public void resistirFrio() {
        System.out.println(nombre + " está resistiendo el frío con su pelaje.");
    }

    @Override
    public void comer() {
        System.out.println(nombre + " está comiendo hierbas (en teoría).");
    }
}