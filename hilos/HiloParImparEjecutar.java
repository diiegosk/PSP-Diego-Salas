public class HiloParImparEjecutar {

    public static void main(String[] args) {

        //Hilo par
        HiloParImpar hiloPar  = new HiloParImpar(1);
        Thread Hilo1 = new Thread(hiloPar);
        Hilo1.start();

        try {
            Hilo1.join();
        }catch (InterruptedException e){
        }
        
        //Hilo impar
        HiloParImpar hiloImpar  = new HiloParImpar(2);
        new Thread(hiloImpar).start();


    }

}
