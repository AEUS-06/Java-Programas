//polimorfismo overraide
//sobreesbri el metodo

public class Polimorfismo_Override {

    public static void main(String[] args) {
        //Objetos
        Programador_ovr p1 = new Programador_ovr();
        Analista_ovr a1 = new Analista_ovr();
        DBA_ovr d1 = new DBA_ovr();
        //Informatico_ovr i1 = new Informatico_ovr();
                
        p1.datos("Axel");//programador
        p1.sueldo(570);
        p1.labor("saca copias");
        
        a1.datos("Atekokoli");
        a1.sueldo(20);
        a1.labor("uso de excel");
        
        d1.datos("Eduardo");
        d1.sueldo(30);
        d1.labor("administrar dba");
        
        /*i1.datos("Axel");
        i1.sueldo(500);
        i1.labor("instalas word");*/

    }
}
