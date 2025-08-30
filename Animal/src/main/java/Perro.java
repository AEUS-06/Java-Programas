public class Perro extends Viviparo {
    private String raza;

    public Perro(String nombre, int tamaño, int edad, int tiempoGestacion, String raza) {
        super(nombre, tamaño, edad, tiempoGestacion);
        this.raza = raza;
    }

    public void ladrar() {
        System.out.println(nombre + " está ladrando.");
    }

    @Override
    public void dormir() {
        System.out.println(nombre + " está durmiendo en su cama.");
    }
}