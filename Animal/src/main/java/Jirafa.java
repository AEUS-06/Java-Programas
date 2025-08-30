public class Jirafa extends Terrestre {
    private double largoCuello;

    public Jirafa(String nombre, int tamaño, int edad, String tipoSuelo, double largoCuello) {
        super(nombre, tamaño, edad, tipoSuelo);
        this.largoCuello = largoCuello;
    }

    public void alcanzarAltura() {
        System.out.println(nombre + " está alcanzando hojas a " + largoCuello + " metros.");
    }

    @Override
    public void comer() {
        System.out.println(nombre + " está comiendo hojas de árboles altos.");
    }
}