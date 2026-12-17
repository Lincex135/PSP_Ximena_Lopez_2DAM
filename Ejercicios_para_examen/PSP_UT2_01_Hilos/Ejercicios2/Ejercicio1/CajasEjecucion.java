package Ejercicios2.Ejercicio1;

import java.util.ArrayList;

public class CajasEjecucion {
    public static void main(String[] args) {
        // Creamos el objeto a compartir entre los hilos
        Cola cola = new Cola();

        // Creamos los hilos productores
        Caja caja1 = new Caja(1, cola);
        Caja caja2 = new Caja(2, cola);
        Caja caja3 = new Caja(3, cola);

        // Creamos los hilos consumidores en un ArrayList para tener un orden de ejecución después
        ArrayList<HiloCliente> clientes = new ArrayList<>();
        clientes.add(new HiloCliente(1,cola));
        clientes.add(new HiloCliente(2,cola));
        clientes.add(new HiloCliente(3,cola));
        clientes.add(new HiloCliente(4,cola));
        clientes.add(new HiloCliente(5,cola));
        clientes.add(new HiloCliente(6,cola));
        clientes.add(new HiloCliente(7,cola));
        clientes.add(new HiloCliente(8,cola));
        clientes.add(new HiloCliente(9,cola));
        clientes.add(new HiloCliente(10,cola));
        clientes.add(new HiloCliente(11,cola));
        clientes.add(new HiloCliente(12,cola));
        clientes.add(new HiloCliente(13,cola));
        clientes.add(new HiloCliente(14,cola));
        clientes.add(new HiloCliente(15,cola));

        // Arrancamos los hilos productores
        caja1.start();
        caja2.start();
        caja3.start();

        // Iniciamos uno a uno en orden los hilos consumidores y hasta que el anterior no termine su ejecucion, no inicia el siguiente
        for (HiloCliente cliAct : clientes) {
            cliAct.start();
            try {
                cliAct.join();
            } catch (InterruptedException e) { }
        }

        // Seteamos la variable de cada caja a false la cual hace que su bucle termine, por lo tanto terminarán
        caja1.setEstaDisponible(false);
        caja2.setEstaDisponible(false);
        caja3.setEstaDisponible(false);

        // Por si acaso, hacemos join para que no termine el main antes
        try {
            caja1.join();
            caja2.join();
            caja3.join();
        }catch(Exception e){}

        // Mensajito final
        System.out.println("Supermercado cerrado");
    }
}
