class Triangulos extends Figura {
    String estilo; // Estilo del triángulo, como "equilátero", "isósceles", etc.

    // Método para calcular el área del triángulo
    double area() {
        return base * altura / 2; // Fórmula del área del triángulo
    }

    // Método para mostrar el estilo del triángulo
    void mostrarEstilo() {
        System.out.println("Triangulo es: " + estilo);
    }
}