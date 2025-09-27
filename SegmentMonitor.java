public class SegmentMonitor {
    private int ocupacion = 0;
    private final int limite;

    public SegmentMonitor(int limite) {
        this.limite = limite;
    }

    public synchronized void entrar() throws InterruptedException {
        while (ocupacion >= limite) {
            wait();
        }
        ocupacion++;
    }

    public synchronized void salir() {
        ocupacion--;
        if (ocupacion < 0) ocupacion = 0;
        notifyAll();
    }
}