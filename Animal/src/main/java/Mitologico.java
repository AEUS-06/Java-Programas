public class Mitologico extends Animal {
    protected String origenMitologia;

    public Mitologico(String nombre, int tamaño, int edad, String origenMitologia) {
        super(nombre, tamaño, edad);
        this.origenMitologia = origenMitologia;
    }

    public void usarPoder() {
        System.out.println(nombre + " está usando su poder de la mitología " + origenMitologia + ".");
    }
}