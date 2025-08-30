public class Tiburon extends Acuatico {
    private int numeroDientes;

    public Tiburon(String nombre, int tamaño, int edad, String tipoAgua, int numeroDientes) {
        super(nombre, tamaño, edad, tipoAgua);
        this.numeroDientes = numeroDientes;
    }

    public void cazar() {
        System.out.println(nombre + " está cazando con sus " + numeroDientes + " dientes.");
    }

    @Override
    public void nadar() {
        System.out.println(nombre + " está nadando rápidamente.");
    }
}