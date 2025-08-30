public class Camaleon extends Reptil {
    private boolean cambiaColor;

    public Camaleon(String nombre, int tamaño, int edad, boolean esVenenoso, boolean cambiaColor) {
        super(nombre, tamaño, edad, esVenenoso);
        this.cambiaColor = cambiaColor;
    }

    public void camuflarse() {
        System.out.println(nombre + " está " + (cambiaColor ? "cambiando de color" : "intentando camuflarse") + ".");
    }

    @Override
    public void desplazarse() {
        System.out.println(nombre + " se está moviendo lentamente.");
    }
}