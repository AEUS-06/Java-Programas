public class Delfin extends Acuatico {
    private int inteligencia;

    public Delfin(String nombre, int tamaño, int edad, String tipoAgua, int inteligencia) {
        super(nombre, tamaño, edad, tipoAgua);
        this.inteligencia = inteligencia;
    }

    public void sonar() {
        System.out.println(nombre + " está usando su sonar (IQ: " + inteligencia + ").");
    }

    @Override
    public void comer() {
        System.out.println(nombre + " está comiendo inteligentemente.");
    }
}