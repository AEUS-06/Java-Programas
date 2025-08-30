public class Directivo extends Empleado{
    //constructor heredado y pase de los parametros al get y al set
    public Directivo(String nombre) {
        super(nombre);
    }
    //sobrescribir parametros
    @Override
    public String toString() {
        return super.toString() + " -> Directivo";
    }
}

