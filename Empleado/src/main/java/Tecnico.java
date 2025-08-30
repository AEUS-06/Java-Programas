public class Tecnico extends Operario {
    //constructor heredado y pase al set y get
    public Tecnico(String nombre) {
        super(nombre);
    }
    //sobrescribir el metodo
    @Override
    public String toString() {
        return super.toString() + " -> Tecnico";
    }
}
