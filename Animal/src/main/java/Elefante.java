public class Elefante extends Mamifero {
    private int tamañoOrejas;

    public Elefante(String nombre, int tamaño, int edad, boolean tienePelo, int tamañoOrejas) {
        super(nombre, tamaño, edad, tienePelo);
        this.tamañoOrejas = tamañoOrejas;
    }

    public void usarTrompa() {
        System.out.println(nombre + " está usando su trompa.");
    }

    @Override
    public void desplazarse() {
        System.out.println(nombre + " está caminando pesadamente.");
    }
}