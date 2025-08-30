public class Perro {
    //ATRIBUTOS
    public String raza;
    public String color;
    private float peso;
    public String nombre;
    private float altura;
    
    //CONSTRUCCTOR
    public Perro(String raza, String color, float peso, String nombre, float altura){
        
        this.raza=raza;
        this.color=color;
        this.nombre=nombre;
        this.peso=peso;
        this.altura=altura;
    }
    //METODOS
    public void ladrar(){
        System.out.println("el Perro "+raza+
                "llamado "+nombre+
                " Esta corriendo");
    }
    public void correr(){
        System.out.println("El perro "+raza+
                " de color "+color+
                " de altura "+altura+
                " de peso "+peso+
                " Esta corriendo");
    }
    public void comer(){
        System.out.println("El perro de nombre "+nombre+
                " y de raza "+raza+
                " Esta comiendo un hueso");
    }
    
}
