
import javax.swing.JOptionPane;

//superclase

public class Informatico {
    //metodos
    public void sueldo(int sueldo){
        JOptionPane.showMessageDialog(null, "tu sueldo es: "+sueldo);
    }
    public void datos(String datos){
        JOptionPane.showMessageDialog(null, "el nombre es: "+datos);
    }
    public void labor(String labor){
        JOptionPane.showMessageDialog(null, "trabajas en: "+labor);
    }
}
