
import javax.swing.JOptionPane;

public class Programador_ovr extends Informatico_ovr{
        //metodos
    @Override//sobrescritura del metodo
    public void sueldo(double sueldo){
        JOptionPane.showMessageDialog(null, "tu pago es:  $"+sueldo);
    }
    @Override
    public void datos(String nombre){
        JOptionPane.showMessageDialog(null, "tu nombre es:  "+nombre);
    }
    @Override
    public void labor(String chamba){
        JOptionPane.showMessageDialog(null, "tu cargo es:  "+chamba);
    }
}
