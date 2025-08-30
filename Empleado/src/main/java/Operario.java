public class Operario extends Empleado{
    //constructor heredado y pase de parametros al get y set
    public Operario(String nombre) {
        super(nombre);
    }
    //sobreescribir datos
    @Override
    public String toString() {
        return super.toString() + " -> Operario";
    }
}

