public class Polimorfismo {

    public static void main(String[] args) {
        //Objetos
        Programador p1 = new Programador();
        Analista a1 = new Analista();
        DBA d1 = new DBA();
        Informatico i1 = new Informatico();
        
        p1.datos("Axel");//programador
        p1.sueldo(50, 278, 500);
        p1.labor("saca copias");
        
        a1.datos("Atekokoli", "Urbina", "UISA");
        a1.sueldo(20, 50, 100);
        a1.labor("uso de excel");
        
        d1.datos("Eduardo");
        d1.sueldo(30, 100, 0);
        d1.labor("administrar dba");
        
        i1.datos("Axel");
        i1.sueldo(500);
        i1.labor("instalas word");
        
    }
}
