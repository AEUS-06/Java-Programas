public class Terrestre extends Animal {
    protected String tipoSuelo;

    public Terrestre(String nombre, int tamaño, int edad, String tipoSuelo) {
        super(nombre, tamaño, edad);
        this.tipoSuelo = tipoSuelo;
    }

    public void correr() {
        System.out.println(nombre + " está corriendo sobre " + tipoSuelo + ".");
    }
}