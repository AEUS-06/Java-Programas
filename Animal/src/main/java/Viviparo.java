public class Viviparo extends Animal {
    protected int tiempoGestacion;

    public Viviparo(String nombre, int tamaño, int edad, int tiempoGestacion) {
        super(nombre, tamaño, edad); // Usando super
        this.tiempoGestacion = tiempoGestacion;
    }

    public void parir() {
        System.out.println(nombre + " pare después de " + tiempoGestacion + " meses.");
    }
}