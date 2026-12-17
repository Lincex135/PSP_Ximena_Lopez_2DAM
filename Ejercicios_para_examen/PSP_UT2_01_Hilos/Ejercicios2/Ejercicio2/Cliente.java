package Ejercicios2.Ejercicio2;

public class Cliente extends Thread {
    private int id;
    private ColaEspera colaGym;

    public Cliente(int id, ColaEspera colaGym) {
        this.id = id;
        this.colaGym = colaGym;
    }

    @Override
    public void run() {
        colaGym.get(id);
    }
}
