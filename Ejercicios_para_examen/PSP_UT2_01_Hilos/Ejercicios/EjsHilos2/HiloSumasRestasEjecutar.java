package Ejercicios.EjsHilos2;

public class HiloSumasRestasEjecutar {
    public static void main(String[] args) {
        HiloSumasRestas hiloSuma1 = new HiloSumasRestas(100,"+");
        HiloSumasRestas hiloResta2 = new HiloSumasRestas(100,"-");
        HiloSumasRestas hiloSuma3 = new HiloSumasRestas(1,"+");
        HiloSumasRestas hiloResta4 = new HiloSumasRestas(1,"-");

        Thread t1 = new Thread(hiloSuma1);
        Thread t2 = new Thread(hiloResta2);
        Thread t3 = new Thread(hiloSuma3);
        Thread t4 = new Thread(hiloResta4);


        t2.start();
        t3.start();
        t4.start();

        try {
            t2.join();
            t3.join();
            t4.join();
        }catch (Exception e){}

        t1.start();

        System.out.println("Numero: " + HiloSumasRestas.getNumero());
    }
}
