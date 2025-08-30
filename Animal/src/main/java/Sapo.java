public class Sapo extends Anfibio {
    private String texturaPiel;

    public Sapo(String nombre, int tamaño, int edad, boolean puedeRespirarAgua, String texturaPiel) {
        super(nombre, tamaño, edad, puedeRespirarAgua);
        this.texturaPiel = texturaPiel;
    }

    public void inflarse() {
        System.out.println(nombre + " se está inflando con su piel " + texturaPiel + ".");
    }

    @Override
    public void comer() {
        System.out.println(nombre + " está atrapando insectos con su lengua.");
    }
}