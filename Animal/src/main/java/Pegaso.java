public class Pegaso extends Mitologico {
    private boolean alas;

    public Pegaso(String nombre, int tamaño, int edad, String origenMitologia, boolean alas) {
        super(nombre, tamaño, edad, origenMitologia);
        this.alas = alas;
    }

    public void volarCeleste() {
        System.out.println(nombre + " está " + (alas ? "volando por el cielo" : "corriendo en tierra") + ".");
    }

    @Override
    public void desplazarse() {
        System.out.println(nombre + " está galopando y volando.");
    }
}