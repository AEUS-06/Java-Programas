public class SETyGET {
    //get obtener
    //set asignacion
    //el encapsulamiento tambien se conoce como modificador 
    
    //ATRIBUTOS
    int numerocontrol;
    String nombre;
    String apellido;
    
    public SETyGET(int numerocontrol1, String nombre1, String apellido1){
        //Inicializando los atributos
        this.numerocontrol=numerocontrol1;
        this.nombre=nombre1;
        this.apellido=apellido1;
    }
    
    //METODOS GET
    int getNumControl(){
        return this.numerocontrol;
    }
    
    String getNombre(){
        return this.nombre;
    }
    
    String getApellido(){
        return this.apellido;
    }
    
    //METODOS SET
    void setNumControl(int numerocontrol1){
        this.numerocontrol=numerocontrol1;
    }
    
    void setNombre(String nombre1){
        this.nombre=nombre1;
    }
    
    void setApellido(String apellido1){
        this.apellido=apellido1;
    }
    
    void VerDatos(){
        System.out.println("el numero de control es: " + numerocontrol);
        System.out.println("el nombre es: " + nombre);
        System.out.println("el apellido es: " + apellido);
    }
}
