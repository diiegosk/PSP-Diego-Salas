public class HiloSumasRestas implements Runnable {

    private static int numero = 1000;

    private String operacion;
    private int numveces;

    //Constructor de la clase
    public HiloSumasRestas(int numveces, String operacion) {
        this.numveces = numveces;
        this.operacion = operacion;
    }

    //Incrementará numero el numvece indicado
    public int incrementar(int numveces) {
    numero = numero + numveces;
        System.out.println("El numero ha sido incrementado " + numveces + " el resultado actual es " + numero);
    return numero;
    }

    //Decrementará numero el numvece indicado
    public int decrementar(int numveces) {
    numero = numero - numveces;
        System.out.println("El numero ha sido decrementado " + numveces + " el resultado actual es " + numero);
    return numero;
    }

    public void run() {
        //Si la operación es “+” se invocará al metodo incrementar
        //Si la operación es “-” se invocará al metodo decrementar

        if (operacion.equals("+")) {
            incrementar(numveces);
        }if (operacion.equals("-")) {
            decrementar(numveces);
        }

    }
}
