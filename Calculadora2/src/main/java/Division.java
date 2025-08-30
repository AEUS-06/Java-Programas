class Division extends Operacion {
    @Override
    public int calcular(int num1, int num2) {
        assert num2 != 0 : "No puedes dividir por cero";
        return num1 / num2;
    }
}
