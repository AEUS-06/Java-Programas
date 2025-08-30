public class Murcielago extends Aereo {
    private boolean usaEco;

    public Murcielago(String nombre, int tamaño, int edad, int alturaMaxima, boolean usaEco) {
        super(nombre, tamaño, edad, alturaMaxima);
        this.usaEco = usaEco;
    }

    public void dormirColgado() {
        System.out.println(nombre + " está durmiendo colgado boca abajo.");
    }

    @Override
    public void desplazarse() {
        System.out.println(nombre + " está volando " + (usaEco ? "con ecolocalización" : "a ciegas") + ".");
    }
}