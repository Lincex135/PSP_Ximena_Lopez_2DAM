package Ejercicios2.Ejercicio2Solucion2;

import java.util.ArrayList;

public class GymEjecutable {
    public static void main(String[] args) {
        ColaEspera colaGym = new ColaEspera();
        SalaEntrenamiento sala = new SalaEntrenamiento(colaGym);

        ArrayList<Cliente> clientes = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            clientes.add(new Cliente(i, colaGym));
        }

        sala.start();

        for (Cliente clienteAct : clientes) {
            clienteAct.start();
        }

        for (Cliente clienteAct : clientes) {
            try {
                clienteAct.join();
            } catch (InterruptedException e) {}
        }

        sala.setCierreSala(true);
        try {
            sala.join();
        } catch (InterruptedException e) {}
        System.out.println("Se cierra el Gym.");
    }
}
