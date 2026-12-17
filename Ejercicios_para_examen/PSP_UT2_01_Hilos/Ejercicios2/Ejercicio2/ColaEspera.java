package Ejercicios2.Ejercicio2;

public class ColaEspera {
    private final int AFORO_MAXIMO = 5;
    private int aforoActual = 0;
    private boolean gymCerrado = false;

    public synchronized int get(int idCliente) {
        while (aforoActual >= AFORO_MAXIMO) {
            try {
                wait();
            } catch (InterruptedException e) {}
        }
        aforoActual++;
        System.out.println("El cliente " + idCliente + " entra a la sala. Aforo actual: " + aforoActual);
        notifyAll();
        return aforoActual;
    }

    public synchronized int put() {
        while (aforoActual <= 0 && !gymCerrado) {
            try {
                wait();
            } catch (InterruptedException e) {}
        }
        if (aforoActual > 0) {
            aforoActual--;
            System.out.println("Sale un cliente de la sala. Aforo actual: " + aforoActual);
            notifyAll();
        }
        return aforoActual;
    }

    public synchronized void cerrarGym() {
        this.gymCerrado = true;
        notifyAll();
    }

    public synchronized int getAforoActual() {
        return aforoActual;
    }
}
