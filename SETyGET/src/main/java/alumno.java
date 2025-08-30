public class alumno {
    //Clase principal
    public static void main(String[] args) {
        //OBJETOS
        SETyGET alumno1 = new SETyGET(1234567, "Axel", "Urbina");
        SETyGET alumno2 = new SETyGET(9876543, "Eduardo", "Secundino");
        
        alumno1.VerDatos();
        alumno2.VerDatos();
        
        //USANDO EL METODO SET PARA CAMBIAR EEL NOBRE DE ALUMNO2
        alumno2.setNombre("Pedro");
        //alumno2.VerDatos();
        //UTILIZANDO EL METODO GET PARA MOSTRAR EL NOMBRE
        System.out.println("nombre con get; " + alumno2.getNombre());
        
        alumno1.setNombre("Felix");
        alumno1.setApellido("Santiago");
        alumno1.setNumControl(202415048);
        alumno1.VerDatos();
        
        alumno2.setNombre("Otro");
        alumno2.setApellido("sdf");
        alumno2.setNumControl(1345);
        alumno2.VerDatos();
    }
}
