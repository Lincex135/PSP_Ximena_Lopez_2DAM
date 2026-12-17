package Ejercicios.EjsHilos1;

public class HiloParImpar implements Runnable{
    private int tipo;

    public HiloParImpar(int tipo) {
        this.tipo = tipo;
    }

    public void run() {
        if (tipo == 1) {
            for (int i=1; i <= 100; i++) {
                if (i % 2 == 0 ) {
                    System.out.println("HILO " + Thread.currentThread().getId() + " generando número par " + i);
                }
            }
        } else if (tipo == 2) {
            for (int i=101; i <= 200; i++) {
                if (i % 2 != 0 ) {
                    System.out.println("HILO " + Thread.currentThread().getId() + " generando número impar " + i);
                }
            }
        }
    }
}
