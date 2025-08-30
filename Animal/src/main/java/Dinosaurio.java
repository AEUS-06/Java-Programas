public class Dinosaurio extends Extinto {
    private String especie;

    public Dinosaurio(String nombre, int tamaño, int edad, int añoExtincion, String especie) {
        super(nombre, tamaño, edad, añoExtincion);
        this.especie = especie;
    }

    public void rugir() {
        System.out.println(nombre + " está rugiendo.");
    }

    @Override
    public void mostrarRegistroFosil() {
        System.out.println("Fósil de " + nombre + " (" + especie + ") extinto en " + añoExtincion + " a.C.");
    }
}