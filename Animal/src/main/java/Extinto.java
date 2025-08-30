public class Extinto extends Animal {
    protected int añoExtincion;

    public Extinto(String nombre, int tamaño, int edad, int añoExtincion) {
        super(nombre, tamaño, edad);
        this.añoExtincion = añoExtincion;
    }

    public void mostrarRegistroFosil() {
        System.out.println(nombre + " se extinguió en el año " + añoExtincion + ".");
    }
}