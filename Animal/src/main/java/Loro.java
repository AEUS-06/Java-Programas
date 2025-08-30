public class Loro extends Aereo {
    private int vocabulario;

    public Loro(String nombre, int tamaño, int edad, int alturaMaxima, int vocabulario) {
        super(nombre, tamaño, edad, alturaMaxima);
        this.vocabulario = vocabulario;
    }

    public void imitar() {
        System.out.println(nombre + " está imitando " + vocabulario + " palabras.");
    }

    @Override
    public void comer() {
        System.out.println(nombre + " está comiendo semillas.");
    }
}