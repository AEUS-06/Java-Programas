public class Cocodrilo extends Reptil {
    private int fuerzaMandibula;

    public Cocodrilo(String nombre, int tamaño, int edad, boolean esVenenoso, int fuerzaMandibula) {
        super(nombre, tamaño, edad, esVenenoso);
        this.fuerzaMandibula = fuerzaMandibula;
    }

    public void acechar() {
        System.out.println(nombre + " está acechando con mandíbulas de " + fuerzaMandibula + " kg.");
    }

    @Override
    public void dormir() {
        System.out.println(nombre + " está durmiendo con un ojo abierto.");
    }
}