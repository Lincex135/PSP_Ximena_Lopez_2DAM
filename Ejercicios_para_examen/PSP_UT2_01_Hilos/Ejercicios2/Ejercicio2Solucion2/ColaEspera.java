package Ejercicios2.Ejercicio2Solucion2;

// Clase intermedia

public class ColaEspera {
    private final int AFORO_MAXIMO = 5; // Aforo permitido en cada sala
    private int aforoActual = 0; // Cantidad de personas en la sala
    private boolean gymCerrado = false;

    // Metodo que ejecutan los clientes
    public synchronized void get(int idCliente) {
        while (aforoActual >= AFORO_MAXIMO) { // mientras el aforo que hay ahora mismo supere o iguale el maximo, el cliente espera
            try {
                wait();
            } catch (InterruptedException e) {
            }
        }
        aforoActual++; // Se suma en uno ya que el cliente entra
        System.out.println("El cliente " + idCliente + " entra a la sala. Aforo actual: " + aforoActual);
        notifyAll(); // notifica al resto para que despierten (inlcuido la sala para que deje entrar a otro)
    }


    // Metodo que ejecuta cada sala para "sacar" a todos los clientes una vez la clase termina
    public synchronized void put() {
        while (aforoActual != AFORO_MAXIMO && !gymCerrado) { // Mientras el aforo no sea el máximo y el gym sigue abierto espera a que entren clientes
            try {
                wait();
            } catch (InterruptedException e) {
            }
        }

        aforoActual -= AFORO_MAXIMO; // VACIA LA SALA
        System.out.println("Salen los " + AFORO_MAXIMO + " clientes de la sala. Aforo actual: " + aforoActual);
        notifyAll(); // Notifica a los clientes para que entren a la sala
    }

    public synchronized void cerrarGym() { // Cierra el gym
        this.gymCerrado = true;
        notifyAll();
    }

    public synchronized int getAforoActual() { // Es llamado por los hilos para comprobar el aforo actual
        return aforoActual;
    }
}
