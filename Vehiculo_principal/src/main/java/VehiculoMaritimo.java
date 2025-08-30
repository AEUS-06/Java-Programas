//subclase-superclase

public class VehiculoMaritimo extends Vehiculo {
    protected double desplazamiento;
    //Constructor
    public VehiculoMaritimo(String marca, String modelo, int año, String color, double precio, double desplazamiento) {
        super(marca, modelo, año, color, precio);
        this.desplazamiento = desplazamiento;
    }

    //sobrecarga de metodos
    public void arrancar(boolean conAncla) {
        if (conAncla) {
            System.out.println(marca + " " + modelo + " esta arrancando con el ancla.");
        } else {
            super.arrancar();
        }
    }

    //sobreescritura de metodos
    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Se mueve a: " + desplazamiento + " nudos");
    }
}
