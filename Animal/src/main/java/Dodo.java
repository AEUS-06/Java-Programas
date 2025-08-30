public class Dodo extends Extinto {
    private String origen;

    public Dodo(String nombre, int tamaño, int edad, int añoExtincion, String origen) {
        super(nombre, tamaño, edad, añoExtincion);
        this.origen = origen;
    }

    public void caminarLento() {
        System.out.println(nombre + " está caminando lentamente.");
    }

    @Override
    public void dormir() {
        System.out.println(nombre + " ya no puede dormir (está extinto).");
    }
}