package Ejercicios.EjsHilos3;

// Clase CuentaBancaria
// Definición de la cuenta con un saldo inicial y de las operaciones para
// ingresar dinero (método ingresarDinero) y sacar dinero (método sacarDinero) la cuenta
class CuentaBancaria {
    //Saldo inicial de la cuenta
    int saldo = 1000;

    //método sacarDinero:
    // nombre -> persona que realiza la operación
    //importe -> cantidad a retirar
    synchronized void sacarDinero (String nombre, int importe)
    {
        if (importe <= saldo) {
            saldo -= importe;
            System.out.println(nombre + " sacó de la cuenta " + importe + "€");
            System.out.println("Saldo actual cuenta " + saldo);
        } else {
            System.out.println(nombre + " no puede sacar "  + importe + "€ -> NO HAY SALDO SUFICIENTE");
        }
//Después de la operación dormir el hilo
        try {
            Thread.sleep(1000);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }

    }

    //método ingresarDinero
    //nombre -> persona que realiza la operación
    //importe -> cantidad a retirar
    synchronized void ingresarDinero (String nombre, int importe)
    {
        saldo += importe;
        System.out.println(nombre + " ingresó en la cuenta " + importe + "€");
        System.out.println("Saldo actual cuenta " + saldo);
        //Después de la operación dormir el hilo
        try {
            Thread.sleep(1000);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

