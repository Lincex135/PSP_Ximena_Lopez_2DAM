package Ejercicios2.Ejercicio2Solucion2;

// Clase productora

public class SalaEntrenamiento extends Thread {
    private ColaEspera colaGym; // Objeto a compartir
    private volatile boolean cierreSala = false; // Indica si la sala esta abierta o cerrada

    public SalaEntrenamiento(ColaEspera colaGym) {
        this.colaGym = colaGym;
    }

    // Simula el tiempo de "entreno" en la sala
    @Override
    public void run() {
        while (!cierreSala || colaGym.getAforoActual() > 0) { // Mientras la sala no este cerrada o haya gente dentro
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            colaGym.put();
        }
        // Si se sale del bucle significa que ya no hay más clientes a la espera y cierra la sala
        System.out.println("AforoActual: " + colaGym.getAforoActual());
        System.out.println("La sala de entrenamiento ha cerrado.");
    }

    // Cierra tanto la sala como el gymnasio entero
    public void setCierreSala(boolean cierreSala) {
        this.cierreSala = cierreSala;
        if (cierreSala) {
            colaGym.cerrarGym();
        }
    }
}
