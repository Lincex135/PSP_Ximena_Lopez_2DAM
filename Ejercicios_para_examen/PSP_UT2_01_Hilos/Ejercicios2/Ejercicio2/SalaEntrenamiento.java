package Ejercicios2.Ejercicio2;

public class SalaEntrenamiento extends Thread {
    private ColaEspera colaGym;
    private volatile boolean cierreSala = false;

    public SalaEntrenamiento(ColaEspera colaGym) {
        this.colaGym = colaGym;
    }

    @Override
    public void run() {
        while (!cierreSala || colaGym.getAforoActual() > 0) {
            colaGym.put();
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("AforoActual: " + colaGym.getAforoActual());
        System.out.println("La sala de entrenamiento ha cerrado.");
    }

    public void setCierreSala(boolean cierreSala) {
        this.cierreSala = cierreSala;
        if (cierreSala) {
            colaGym.cerrarGym();
        }
    }
}
