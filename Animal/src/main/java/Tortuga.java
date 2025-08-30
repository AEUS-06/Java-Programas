public class Tortuga extends Oviparo {
    private String tipoCaparazon;

    public Tortuga(String nombre, int tamaño, int edad, String tipoHuevo, String tipoCaparazon) {
        super(nombre, tamaño, edad, tipoHuevo);
        this.tipoCaparazon = tipoCaparazon;
    }

    public void esconderse() {
        System.out.println(nombre + " se está escondiendo en su caparazón " + tipoCaparazon + ".");
    }

    @Override
    public void desplazarse() {
        System.out.println(nombre + " se está moviendo lentamente.");
    }
}