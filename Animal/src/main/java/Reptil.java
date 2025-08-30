public class Reptil extends Animal {
    protected boolean esVenenoso;

    public Reptil(String nombre, int tamaño, int edad, boolean esVenenoso) {
        super(nombre, tamaño, edad);
        this.esVenenoso = esVenenoso;
    }

    public void tomarSol() {
        System.out.println(nombre + " está tomando el sol.");
    }
}