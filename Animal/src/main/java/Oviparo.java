public class Oviparo extends Animal {
    protected String tipoHuevo;

    public Oviparo(String nombre, int tamaño, int edad, String tipoHuevo) {
        super(nombre, tamaño, edad); // Usando super
        this.tipoHuevo = tipoHuevo;
    }

    public void incubar() {
        System.out.println(nombre + " incuba huevos " + tipoHuevo + ".");
    }
}