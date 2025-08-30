class DatosEstudiante {
    //VARIABLES Y ATRIBUTOS
    public String nombre;
    public int grupo;
    private String apellidos;
    
    //CONSTRUCTOR
    public DatosEstudiante(String nombre1, String apellido1, int grupo1){
        this.nombre=nombre1;
        this.apellidos=apellido1;
        this.grupo=grupo1;
    }
    
    //METODO SET PARA EL NOMBRE
    public String setDatos(String nombre1){
        return this.nombre=nombre1;
    }
    
    //METODO SET PARA EL GRUPO CON SOBRECARGA
    public int setDatos(int grupo1){
        return this.grupo=grupo1;
    }
    
    //METODO SET PARA EL APEDILLO
    public String setApellido(String apellido1){
        return this.apellidos=apellido1;
    }
    
    //METODOS GET PARA EL NOMBRE
    public String getnombre(){
        return this.nombre;
    }

    //METODO GET PARA EL GRUPO
    public int getgrupo(){
      return this.grupo;
    }

    //METODO GET PARA EL APELLIDO
    public String getapellido(){
      return this.apellidos;
    } 
    
    //PARA VER LOS DATOS
    public void Verdatos(){
        System.out.println("nombre: " + nombre);
        System.out.println("apellido: " + apellidos);
        System.out.println("grupo: " + grupo);
        System.out.println("No adelantes MATERIA");
    }
}
