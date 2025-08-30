public class Vaca extends Mamifero {
    private double litrosLeche;

    public Vaca(String nombre, int tamaño, int edad, boolean tienePelo, double litrosLeche) {
        super(nombre, tamaño, edad, tienePelo);
        this.litrosLeche = litrosLeche;
    }

    public void mugir() {
        System.out.println(nombre + " está mugiendo.");
    }

    @Override
    public void amamantar() {
        System.out.println(nombre + " está produciendo " + litrosLeche + " litros de leche.");
    }
}