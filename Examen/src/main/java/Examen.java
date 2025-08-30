public class Examen {
    public static void main(String[] args) {
        Persona m1 = new Persona("Maria", 9, (float) 1.40, 45);
        Persona j1 = new Persona("Jose", 9, (float) 1.46, (float) 49.5);
        
        //Metosdos para el Objeto uno (Maria)
        m1.jugar();
        m1.hablar();
        m1.comer();
        m1.brincar();
        
        //Metodos para el objeto 2 (Jose)
        j1.jugar();
        j1.hablar();
        j1.comer();
        j1.brincar();
    }
}
