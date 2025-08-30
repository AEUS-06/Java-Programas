public class Persona {
    //ATributos
    public String nombre;
    public int edad;
    public float altura;
    public float peso;
    
    //CONSTRUCTOR
    public Persona(String nombre, int edad, float altura, float peso){
        this.nombre=nombre;
        this.edad=edad;
        this.altura=altura;
        this.peso=peso;
    }
    
    //METODOS
    public void jugar(){
        System.out.println(nombre+" de edad de "+edad+
                " de estatura: "+altura+
                " esta jugando");
    }
    public void hablar(){
        System.out.println(nombre+" de edad "+edad+
                "esta hablando sobre videojuegos");
    }
    public void comer(){
        System.out.println(nombre+" de estatura "+altura+
                " y de peso "+peso+
                " esta comiendo");
    }
    public void brincar(){
        System.out.println(nombre+" de altura "+altura+
                " esta saltando");
    }
    
}
