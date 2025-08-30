public class Mamifero extends Animal {
    protected boolean tienePelo;

    public Mamifero(String nombre, int tamaño, int edad, boolean tienePelo) {
        super(nombre, tamaño, edad);
        this.tienePelo = tienePelo;
    }

    public void amamantar() {
        System.out.println(nombre + " está amamantando a sus crías.");
    }
}