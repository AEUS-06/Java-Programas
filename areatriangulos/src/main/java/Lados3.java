class Lados3 {
    public static void main(String[] args) {
        // Crear dos objetos de tipo Triangulo
        Triangulos t1 = new Triangulos();
        Triangulos t2 = new Triangulos();

        // Valores para t1 - inicialisar
        t1.base = 4.0;
        t1.altura = 4.0;
        t1.estilo = "Estilo 1";

        // Valores para t2 - inicialisar
        t2.base = 8.0;
        t2.altura = 12.0;
        t2.estilo = "Estilo 2";

        // Datos
        System.out.println("Información para T1: ");
        t1.mostrarEstilo(); // Muestra el estilo de t1
        t1.mostrarDimension(); // Muestra la base y altura de t1
        System.out.println("Su área es: " + t1.area()); // Calcula y muestra el área de t1
        System.out.println();

        // Datos
        System.out.println("Información para T2: ");
        t2.mostrarEstilo(); // Muestra el estilo de t2
        t2.mostrarDimension(); // Muestra la base y altura de t2
        System.out.println("Su área es: " + t2.area()); // Calcula y muestra el área de t2
    }
}