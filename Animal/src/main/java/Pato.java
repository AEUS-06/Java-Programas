public class Pato extends Oviparo {
    private boolean puedeVolar;

    public Pato(String nombre, int tamaño, int edad, String tipoHuevo, boolean puedeVolar) {
        super(nombre, tamaño, edad, tipoHuevo);
        this.puedeVolar = puedeVolar;
    }

    public void graznar() {
        System.out.println(nombre + " está graznando.");
    }

    @Override
    public void desplazarse() {
        if (puedeVolar) {
            System.out.println(nombre + " está volando y nadando.");
        } else {
            System.out.println(nombre + " está nadando.");
        }
    }
}