package Ejercicios2.Ejercicio2Solucion2;

public class Cliente extends Thread {
    private int id;
    private ColaEspera colaGym; // Objeto a compartir

    public Cliente(int id, ColaEspera colaGym) {
        this.id = id;
        this.colaGym = colaGym;
    }

    // Simula la llegada de un Cliente en el gym, ya se decidirá si le toca esperar o entra a la clase
    @Override
    public void run() {
        colaGym.get(id);
    }
}
