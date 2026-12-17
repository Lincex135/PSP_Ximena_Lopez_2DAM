package Ejercicios.EjsHilos2;

public class HiloSumasRestas implements Runnable {
    private static int numero = 1000;
    private int numveces;
    private String operacion;

    //Constructor de la clase
    public HiloSumasRestas(int numveces, String operacion) {
        this.numveces = numveces;
        this.operacion = operacion;
    }

    //Incrementará numero el numvece indicado
    public int incrementar(int numveces) {
        for (int i = 1; i <= numveces; i++) {
            numero += 1;
        }
        return numero;
    }

    //Decrementará numero el numvece indicado
    public int decrementar(int numveces) {
        for (int i = 1; i <= numveces; i++) {
            numero -= 1;
        }
        return numero;
    }

    public void run() {
        //Si la operación es “+” se invocará al método incrementar
        //Si la operación es “-” se invocará al método decrementar
        if (operacion.equals("+")) {
            incrementar(numveces);
        } else if (operacion.equals("-")) {
            decrementar(numveces);
        }
    }

    public static int getNumero() {
        return numero;
    }
}

