package Ejercicios2.Ejercicio1;

// CLASE CONSUMIDORA

public class HiloCliente extends Thread {
    private int numCli; // ID del cliente
    private Cola cola; // Objeto compartido con productores

    public HiloCliente(int numCli, Cola cola) {
        this.numCli = numCli;
        this.cola = cola;
    }

    // Simplemente consume
    public void run() {
        cola.get(numCli);
    }
}
