public class Serpiente extends Reptil {
    private double longitud;

    public Serpiente(String nombre, int tamaño, int edad, boolean esVenenoso, double longitud) {
        super(nombre, tamaño, edad, esVenenoso);
        this.longitud = longitud;
    }

    public void morder() {
        System.out.println(nombre + " está mordiendo " + (esVenenoso ? "con veneno" : "sin veneno") + ".");
    }

    @Override
    public void tomarSol() {
        System.out.println(nombre + " está tomando el sol enroscada.");
    }
}