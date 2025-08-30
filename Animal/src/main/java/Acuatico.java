public class Acuatico extends Animal {
    protected String tipoAgua;

    public Acuatico(String nombre, int tamaño, int edad, String tipoAgua) {
        super(nombre, tamaño, edad); // Usando super
        this.tipoAgua = tipoAgua;
    }

    public void nadar() {
        System.out.println(nombre + " nada en " + tipoAgua + ".");
    }
}