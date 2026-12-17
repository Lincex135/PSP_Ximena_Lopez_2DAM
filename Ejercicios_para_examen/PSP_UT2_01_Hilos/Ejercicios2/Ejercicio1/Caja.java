package Ejercicios2.Ejercicio1;

// CLASE PRODUCTORA

public class Caja extends Thread{
    private int numCaja; // ID de la caja
    private boolean estaDisponible; // Para terminar el bucle cuando quiera / apagar la caja
    private Cola cola; // Objeto conpartido con los consumidores

    public Caja(int numCaja, Cola cola) {
        this.numCaja = numCaja;
        estaDisponible = true;
        this.cola = cola;
    }

    // Las cajas simulan que atienden
    public void run() {
        while (estaDisponible) {
            int numCliente = cola.put(numCaja);
            System.out.println("Caja " + numCaja + " atendiendo al cliente " + numCliente);
            try {
                sleep(5000);
            } catch (InterruptedException e) {
            }
            System.out.println("Caja " + numCaja + " terminó con el cliente " + numCliente);
        }
    }

    public void setEstaDisponible(boolean estaDisponible) {
        this.estaDisponible = estaDisponible;
    }
}
