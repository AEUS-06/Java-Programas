public class Dragon extends Mitologico {
    private boolean puedeEscupirFuego;

    public Dragon(String nombre, int tamaño, int edad, String origenMitologia, boolean puedeEscupirFuego) {
        super(nombre, tamaño, edad, origenMitologia);
        this.puedeEscupirFuego = puedeEscupirFuego;
    }

    public void volarFuego() {
        System.out.println(nombre + " está " + (puedeEscupirFuego ? "escupiendo fuego" : "volando sin fuego") + ".");
    }

    @Override
    public void usarPoder() {
        System.out.println(nombre + " está usando su poder de " + origenMitologia + ".");
    }
}