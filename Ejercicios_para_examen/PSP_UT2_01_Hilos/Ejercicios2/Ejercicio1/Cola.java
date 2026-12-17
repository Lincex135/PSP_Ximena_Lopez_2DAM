package Ejercicios2.Ejercicio1;

// CLASE A COMPARTIR

public class Cola {
    private int numCaja; // ID del hilo productor
    private int numCliente; // ID del hilo consumidor
    private String estado = "libre"; // DEFINE EL ESTADO DE LA CAJA, PUEDE SER LIBRE, ESPERANDO U OCUPADA

    // Metodo el cual usarán los hilos consumidores
    public synchronized int get(int numCliente) {
        // Queda a la espera hasta que la cola se llene ("mientras el estado sea esperando se queda en wait()")
        while (!estado.equals("esperando")) {
            try {
                wait();
            } catch (InterruptedException e) { }
        }

        // Ponemos el id del cliente en la clase para ser usada
        this.numCliente = numCliente;
        estado = "ocupada"; // cambiamos el estado de la caja a ocupada, ya que esto indica que hay un cliente en ella
        notifyAll(); // notificamos a todos los hilos para que despierten
        return numCaja;
    }


    public synchronized int put(int numCaja) {
        // Queda a la espera hasta que la cola se vacíe ("mientras haya datos en la cola espero en wait()")
        while (!estado.equals("libre")) {
            try {
                wait();
            } catch (InterruptedException e) { }
        }

        // Ponemos el id de la caja en la clase para ser usada
        this.numCaja = numCaja;
        estado = "esperando"; // Cambiamos el estado a esperando al ID del consumidor hasta que sea recibido
        notifyAll();

        // PARA ESPERAR A QUE EL CLIENTE NOTIFIQUE Y SE LEA SU ID ANTES DE MANDAR QUE SE ESCRIBA EN SU RUN
        while (estado.equals("esperando")) {
            try {
                wait();
            } catch (InterruptedException e) { }
        }

        estado = "libre"; // La caja ya recogió el ID de cliente y deja el estado de la caja en "libre" para ser usada
        notifyAll(); // Notifica a los demás hilos
        return numCliente;
    }
}
