public class pricipalsilla {
    public static void main(String[] args) {
        Silla s1 = new Silla("metal", "negro", "100cm");
        Silla s2 = new Silla("madera", "cafe", "90cm");
        Silla s3 = new Silla("plastico", "blanco", "80cm");
        
        s1.sentarse();
        s1.colocar();
        s1.subir();
        
        s2.sentarse();
        s2.colocar();
        s2.subir();
        
        s3.sentarse();
        s3.colocar();
        s3.subir();
    }
}
