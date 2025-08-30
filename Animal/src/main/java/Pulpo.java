public class Pulpo extends Acuatico {
    private int cantidadBrazos;

    public Pulpo(String nombre, int tamaño, int edad, String tipoAgua, int cantidadBrazos) {
        super(nombre, tamaño, edad, tipoAgua);
        this.cantidadBrazos = cantidadBrazos;
    }

    public void camuflarse() {
        System.out.println(nombre + " se está camuflando con sus " + cantidadBrazos + " brazos.");
    }

    @Override
    public void desplazarse() {
        System.out.println(nombre + " se está moviendo con sus brazos.");
    }
}