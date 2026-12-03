import Ejercicios.HiloParImpar;

public class HiloSumasRestasEjecutar {


    public static void main(String[] args) {

        //Hilo suma 1 (Comentado para el apartado b)

        /**
        HiloSumasRestas HiloSum1  = new HiloSumasRestas(100, "+");
        Thread HiloSuma1 = new Thread(HiloSum1);
        HiloSuma1.start();

        try {
            HiloSuma1.join();
        }catch (InterruptedException e){}
        **/


        //Hilo resta 2
        HiloSumasRestas HiloRes2  = new HiloSumasRestas(100, "-");
        Thread HiloResta2 = new Thread(HiloRes2);
        HiloResta2.start();

        try {
            HiloResta2.join();
        }catch (InterruptedException e){}

        //Hilo suma 3
        HiloSumasRestas HiloSum3  = new HiloSumasRestas(1, "+");
        Thread HiloSuma3 = new Thread(HiloSum3);
        HiloSuma3.start();

        try {
            HiloSuma3.join();
        }catch (InterruptedException e){}

        //Hilo resta 4
        HiloSumasRestas HiloRes4  = new HiloSumasRestas(1, "-");
        Thread HiloResta4 = new Thread(HiloRes4);
        HiloResta4.start();

        try {
            HiloResta4.join();
        }catch (InterruptedException e){}



    }

}
