//superclase
public class Vehiculo {
    //Atributos
    protected String marca;
    protected String modelo;
    protected int año;
    protected String color;
    protected double precio;
    //Constructor
    public Vehiculo(String marca, String modelo, int año, String color, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.color = color;
        this.precio = precio;
    }
    //metodos
    public void arrancar() {
        System.out.println(marca + " " + modelo + " está arrancando.");
    }

    public void frenar() {
        System.out.println(marca + " " + modelo + " está frenando.");
    }

    public void acelerar() {
        System.out.println(marca + " " + modelo + " está acelerando.");
    }

    public void pip() {
        System.out.println(marca + " " + modelo + " está tocando bocina.");
    }

    public void mostrarInfo() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Año: " + año + ", Color: " + color + ", Precio: " + precio);
    }
    
    public static void main(String[] args) {
        //Objetos de vehiculops terrestres
        Auto auto = new Auto("Toyota", "Ce535fv", 2020, "Rojo", 20000, 4, 4);
        Moto moto = new Moto("Honda", "CB500F", 2019, "Negro", 6500, 2, "Deportiva");

        //Objetos de vehiculos aereso
        Avion avion = new Avion("Boeing", "107", 2018, "Blanco", 40000000, 13000, 4);
        Helicoptero helicoptero = new Helicoptero("Airbus", "H125", 2021, "Azul", 3000000, 6000, 1);

        //Objetos de vehiculos maritimos
        Barco barco = new Barco("Yamaha", "tef67e", 2022, "Blanco", 70000, 10, 6.4);
        Submarino submarino = new Submarino("barco", "3634r", 2015, "Gris", 200000000, 48000, 400);

        System.out.println("Vehículos Terrestres");
        auto.arrancar(true);
        auto.mostrarInfo();
        moto.arrancar(false);
        moto.mostrarInfo();

        System.out.println("\nVehículos Aéreos");
        avion.arrancar(true);
        avion.mostrarInfo();
        helicoptero.arrancar(false);
        helicoptero.mostrarInfo();

        System.out.println("\nVehículos Marítimos");
        barco.arrancar(true);
        barco.mostrarInfo();
        submarino.arrancar(false);
        submarino.mostrarInfo();
    }
}

    

