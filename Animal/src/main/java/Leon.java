public class Leon extends Terrestre {
    private boolean melena;

    public Leon(String nombre, int tamaño, int edad, String tipoSuelo, boolean melena) {
        super(nombre, tamaño, edad, tipoSuelo);
        this.melena = melena;
    }

    public void rugir() {
        System.out.println(nombre + " está rugiendo " + (melena ? "con su melena" : "sin melena") + ".");
    }

    @Override
    public void correr() {
        System.out.println(nombre + " está corriendo en la " + tipoSuelo + ".");
    }
}