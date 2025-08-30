public class Anfibio extends Animal {
    protected boolean puedeRespirarAgua;

    public Anfibio(String nombre, int tamaño, int edad, boolean puedeRespirarAgua) {
        super(nombre, tamaño, edad);
        this.puedeRespirarAgua = puedeRespirarAgua;
    }

    public void cambiarAmbiente() {
        System.out.println(nombre + " está cambiando entre agua y tierra.");
    }
}