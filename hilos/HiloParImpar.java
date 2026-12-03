public class HiloParImpar implements Runnable {

    private int tipo;
    public HiloParImpar(int tipo) {
        this.tipo = tipo;
    }

    @Override
    public void run() {

        if (tipo == 1) {
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0) {
                System.out.println("Hilo Par generando numero: " + i);
            }
        }
        }else{
            for (int i = 101; i <= 200; i++) {
                if (i % 2 != 0) {
                    System.out.println("Hilo Impar generando numero: " + i);
                }
            }
        }

    }
}
