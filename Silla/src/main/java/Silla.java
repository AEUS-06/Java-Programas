public class Silla {
    //ATRIBUTOS
    protected String material;
    public String color;
    private String altura;
    
    //CONSTRUCTOR
    public Silla(String material1, String color1, String altura1){
        
        this.material=material1;
        this.color=color1;
        this.altura=altura1;
    }
    
    //METODOS
    public void sentarse(){
        System.out.println("Te has sentado en la silla de "+material);
    }
    public void colocar(){
        System.out.println("has puesto tus cosas en la sila de color "+color);
    }
    public void subir(){
        System.out.println("te has subido a las silla de altura "+altura);
    }
}
