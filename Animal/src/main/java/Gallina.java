public class Gallina extends Oviparo {
    private String colorPlumas;

    public Gallina(String nombre, int tamaño, int edad, String tipoHuevo, String colorPlumas) {
        super(nombre, tamaño, edad, tipoHuevo);
        this.colorPlumas = colorPlumas;
    }

    public void cacarear() {
        System.out.println(nombre + " está cacareando.");
    }

    @Override
    public void comer() {
        System.out.println(nombre + " está picoteando comida.");
    }
}