import javax.swing.JOptionPane;

public class Herencia {

    public static void main(String[] args) {
        //Objetos
        Superclase objeto1 = new Superclase();
        clasehija objeto2 = new clasehija();
        
        objeto1.chambear();
        objeto2.chambear();
        
        JOptionPane.showMessageDialog(null, "El mensaje es: "+objeto1.oficio);
    }
}
