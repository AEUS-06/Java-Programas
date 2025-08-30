public class Oficial extends  Operario{
    //consstructor heredado y pase de parametro al get
    public Oficial(String nombre) {
        super(nombre);
    }
    //sobreescritura del metodo
    @Override
    public String toString() {
        return super.toString() + " -> Oficial";
    }
}

