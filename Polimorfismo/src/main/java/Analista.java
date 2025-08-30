import javax.swing.JOptionPane;

public class Analista extends Informatico{
    //sobrecarga del metodo
    //metodos con el mismo nombre pero hacen cosas distintas
    //metodos
    public void sueldo(int horas, double pagoH, double extras){
        JOptionPane.showMessageDialog(null, 
                "tu pago por hora es de: "+pagoH+
                "trabajaste: "+horas+
                "tus extras: "+extras);
    }
    public void datos(String nombre, String apellidos, String curp){
        JOptionPane.showMessageDialog(null, 
                "El nombre es: "+nombre+
                "el apellido es: "+apellidos+
                "su curp es: "+curp);
    }
    public void labor(String chamba){
        JOptionPane.showMessageDialog(null, "tu trabajo es: "+chamba);
    }
}
