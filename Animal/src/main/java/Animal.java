public class Animal {
    protected String nombre;
    protected int tamaño;
    protected int edad;

    public Animal(String nombre, int tamaño, int edad) {
        this.nombre = nombre;
        this.tamaño = tamaño;
        this.edad = edad;
    }

    public void comer() {
        System.out.println(nombre + " está comiendo.");
    }

    public void dormir() {
        System.out.println(nombre + " está durmiendo.");
    }

    public void desplazarse() {
        System.out.println(nombre + " se está desplazando.");
    }

    public static void main(String[] args) {
        System.out.println("=== DEMOSTRACIÓN COMPLETA DE HERENCIA ===");
        
        // 1. Animal base
        Animal animal = new Animal("Genérico", 1, 1);
        animal.comer();
        animal.dormir();
        System.out.println();

        // 2. Ovíparos
        Gallina gallina = new Gallina("Clarita", 2, 1, "blanco", "marrón");
        gallina.incubar();
        gallina.cacarear();
        
        Tortuga tortuga = new Tortuga("Donatello", 5, 10, "duro", "verde");
        tortuga.esconderse();
        
        Pato pato = new Pato("Lucas", 2, 3, "verde", true);
        pato.graznar();
        System.out.println();

        // 3. Vivíparos
        Perro perro = new Perro("Rex", 3, 5, 2, "Labrador");
        perro.ladrar();
        
        Gato gato = new Gato("Misi", 2, 3, 1, "negro");
        gato.maullar();
        
        Caballo caballo = new Caballo("Spirit", 5, 7, 11, 60);
        caballo.relinchar();
        System.out.println();

        // 4. Acuáticos
        Tiburon tiburon = new Tiburon("Tiburbón", 5, 8, "océano", 300);
        tiburon.cazar();
        
        Delfin delfin = new Delfin("Flipper", 2, 6, "mar", 95);
        delfin.sonar();
        
        Pulpo pulpo = new Pulpo("Paul", 1, 2, "océano", 8);
        pulpo.camuflarse();
        System.out.println();

        // 5. Aéreos
        Aguila aguila = new Aguila("Thor", 1, 4, 1000, 2.5);
        aguila.volar();
        
        Loro loro = new Loro("Pepe", 1, 2, 200, 50);
        loro.imitar();
        
        Murcielago murcielago = new Murcielago("Batman", 1, 2, 300, true);
        murcielago.dormirColgado();
        System.out.println();

        // 6. Extintos
        Dinosaurio dinosaurio = new Dinosaurio("T-Rex", 10, 30, 65000000, "Tiranosaurio");
        dinosaurio.rugir();
        
        Mamut mamut = new Mamut("Manny", 4, 20, 4000, 3);
        mamut.resistirFrio();
        
        Dodo dodo = new Dodo("Dodo", 1, 3, 1681, "Mauricio");
        dodo.caminarLento();
        System.out.println();

        // 7. Mamíferos
        Vaca vaca = new Vaca("Lola", 3, 5, true, 20.5);
        vaca.mugir();
        
        Elefante elefante = new Elefante("Dumbo", 6, 10, false, 2);
        elefante.usarTrompa();
        
        Humano humano = new Humano("Juan", 2, 30, true, "Español");
        humano.pensar();
        System.out.println();

        // 8. Reptiles
        Serpiente serpiente = new Serpiente("Kaa", 3, 5, true, 2.5);
        serpiente.morder();
        
        Camaleon camaleon = new Camaleon("Rango", 1, 2, false, true);
        camaleon.camuflarse();
        
        Cocodrilo cocodrilo = new Cocodrilo("Coco", 5, 15, false, 500);
        cocodrilo.acechar();
        System.out.println();

        // 9. Anfibios
        Rana rana = new Rana("Gustavo", 1, 1, true, true);
        rana.croar();
        
        Sapo sapo = new Sapo("Pepe", 1, 2, false, "rugosa");
        sapo.inflarse();
        
        Salamandra salamandra = new Salamandra("Sally", 1, 2, true, true);
        salamandra.regenerarCola();
        System.out.println();

        // 10. Terrestres
        Leon leon = new Leon("Simba", 4, 8, "sabana", true);
        leon.rugir();
        
        Cebra cebra = new Cebra("Rayas", 3, 5, "pradera", "blanco y negro");
        cebra.correrRapido();
        
        Jirafa jirafa = new Jirafa("Melman", 6, 12, "sabana", 2.5);
        jirafa.alcanzarAltura();
        System.out.println();

        // 11. Mitológicos
        Dragon dragon = new Dragon("Smaug", 8, 200, "Nórdica", true);
        dragon.volarFuego();
        
        Fenix fenix = new Fenix("Fawkes", 2, 1000, "Griega", true);
        fenix.resurgir();
        
        Pegaso pegaso = new Pegaso("Pegasus", 4, 50, "Griega", true);
        pegaso.volarCeleste();
    }
}