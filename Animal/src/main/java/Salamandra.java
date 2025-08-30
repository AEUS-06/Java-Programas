public class Salamandra extends Anfibio {
    private boolean regeneracion;

    public Salamandra(String nombre, int tamaño, int edad, boolean puedeRespirarAgua, boolean regeneracion) {
        super(nombre, tamaño, edad, puedeRespirarAgua);
        this.regeneracion = regeneracion;
    }

    public void regenerarCola() {
        System.out.println(nombre + " está " + (regeneracion ? "regenerando" : "intentando regenerar") + " su cola.");
    }

    @Override
    public void dormir() {
        System.out.println(nombre + " está durmiendo bajo una roca.");
    }
}