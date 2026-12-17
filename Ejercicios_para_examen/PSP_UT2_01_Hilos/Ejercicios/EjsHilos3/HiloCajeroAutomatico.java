package Ejercicios.EjsHilos3;

// Clase Principal
public class HiloCajeroAutomatico {
    public static void main(String[] args)
    {

        // Código de la clase principal
        CuentaBancaria cuentaBancaria = new CuentaBancaria();
        String padre = "Padre", madre = "Madre", hijo1 = "Hijo1", hijo2 = "Hijo2", abuelo = "Abuelo";

        HiloIngresarDinero hid1 = new HiloIngresarDinero(cuentaBancaria,padre,200);
        HiloSacarDinero hsd1 = new HiloSacarDinero(cuentaBancaria,madre,800);
        HiloIngresarDinero hid2 = new HiloIngresarDinero(cuentaBancaria,hijo1,300);
        HiloSacarDinero hsd2 = new HiloSacarDinero(cuentaBancaria,hijo2,800);
        HiloSacarDinero hsd3 = new HiloSacarDinero(cuentaBancaria,abuelo,600);

        hid1.start();
        hsd1.start();
        hid2.start();
        hsd2.start();
        hsd3.start();

        // Tanto con los join como sin ellos el programa no varía, ya que los métodos de Cuenta bancaria
        // al ser sincronizados se ejecutan aleatoriamente de uno en uno, pero sin terminar antes que el main

//        try {
//            hid1.join();
//            hsd1.join();
//            hid2.join();
//            hsd2.join();
//            hsd3.join();
//        } catch (InterruptedException e) {}


    }
}

