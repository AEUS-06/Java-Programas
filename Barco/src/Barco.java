public abstract class Barco {



    public abstract void navegar();
    public abstract void cargar(String tipoCarga); // sobrescrito
    public abstract void alerta(); // sobrescrito

    // Sobrecarga de método detener()
    public void detener() {
        System.out.println("El barco se detiene.");
    }
//aqui dice cuanto tiempo se detiene
    public void detener(int segundos) {
        System.out.println("El barco se detiene durante " + segundos + " segundos.");
    }
//aqui explica porque se detiene el barco 
    public void detener(String motivo) {
        System.out.println("El barco se detiene por el motivo: " + motivo);
    }
}





  
