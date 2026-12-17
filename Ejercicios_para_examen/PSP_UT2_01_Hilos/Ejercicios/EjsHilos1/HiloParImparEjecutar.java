package Ejercicios.EjsHilos1;

public class HiloParImparEjecutar {
    public static void main(String[] args) {
        HiloParImpar h1 = new HiloParImpar(1);
        HiloParImpar h2 = new HiloParImpar(2);

        Thread t2 = new Thread(h2);
        t2.start();
        try {
            t2.join();
        }catch (Exception e) {}

        new Thread(h1).start();


    }
}
