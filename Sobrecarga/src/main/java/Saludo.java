public class Saludo {
    
    private String nombre;
    int entero = 5;
    float decimal = 1.5f;
    
    public Saludo(String nombre){
        setnombre(nombre);
    }
    
    void setnombre(String nombre){
        this.nombre=nombre;
    }
    
    public void saludar(String nombrePersona){
        System.out.println("como estas: "+nombrePersona);
    }
    
    void saludar(){
        System.out.println("hola desde aqui: "+nombre);
    }
    
    protected void saludar(int  x){
        System.out.println("hola desde entero: "+entero);
    }
    
    public void saludar(float y){
        System.out.println("hola desde float: "+decimal);
    }
}
