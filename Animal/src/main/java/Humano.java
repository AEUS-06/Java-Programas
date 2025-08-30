public class Humano extends Mamifero {
    private String lenguaje;

    public Humano(String nombre, int tamaño, int edad, boolean tienePelo, String lenguaje) {
        super(nombre, tamaño, edad, tienePelo);
        this.lenguaje = lenguaje;
    }

    public void pensar() {
        System.out.println(nombre + " está pensando en " + lenguaje + ".");
    }

    @Override
    public void comer() {
        System.out.println(nombre + " está comiendo con cubiertos.");
    }
}