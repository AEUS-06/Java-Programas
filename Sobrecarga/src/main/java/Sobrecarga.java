public class Sobrecarga {

    public static void main(String[] args) {
        
        Saludo p1 = new Saludo("Eduardo");
        
        p1.saludar("Axel");
        p1.saludar();
        p1.saludar(0);
        p1.saludar(0);
    }
}
