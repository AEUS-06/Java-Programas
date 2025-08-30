public class Cebra extends Terrestre {
    private String rayas;

    public Cebra(String nombre, int tamaño, int edad, String tipoSuelo, String rayas) {
        super(nombre, tamaño, edad, tipoSuelo);
        this.rayas = rayas;
    }

    public void correrRapido() {
        System.out.println(nombre + " está corriendo rápido con sus rayas " + rayas + ".");
    }

    @Override
    public void desplazarse() {
        System.out.println(nombre + " está galopando.");
    }
}