import javax.swing.JOptionPane;

public class Programador extends Informatico{
    //sobrecarga del metodo
    //metodos con el mismo nombre pero hacen cosas distintas
    //metodos
    //metodos
    public void sueldo(int horas, double pagoH, double extras){
        JOptionPane.showMessageDialog(null, 
                "tu pago por hora es de: "+pagoH);
    }
    public void datos(String nombre){
        JOptionPane.showMessageDialog(null, "el nombre es: "+nombre);
    }
    public void labor(String chamba){
        JOptionPane.showMessageDialog(null, "trabajas en: "+chamba);
    }
}
