public class Fenix extends Mitologico {
    private boolean renace;

    public Fenix(String nombre, int tamaño, int edad, String origenMitologia, boolean renace) {
        super(nombre, tamaño, edad, origenMitologia);
        this.renace = renace;
    }

    public void resurgir() {
        System.out.println(nombre + " está " + (renace ? "renaciendo" : "intentando renacer") + " de sus cenizas.");
    }

    @Override
    public void dormir() {
        System.out.println(nombre + " está durmiendo en llamas.");
    }
}