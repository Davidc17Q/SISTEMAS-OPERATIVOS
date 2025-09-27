public class TrafficController {
    private int enTramoAzul = 0;
    private int enTramoVerde = 0;

    public synchronized void entrarTramoAzul() throws InterruptedException {
        while (enTramoAzul >= 4) {
            wait();
        }
        enTramoAzul++;
    }

    public synchronized void salirTramoAzul() {
        if (enTramoAzul > 0) enTramoAzul--;
        notifyAll();
    }

    public synchronized void entrarTramoVerde() throws InterruptedException {
        while (enTramoVerde >= 6) {
            wait();
        }
        enTramoVerde++;
    }

    public synchronized void salirTramoVerde() {
        if (enTramoVerde > 0) enTramoVerde--;
        notifyAll();
    }

    // getters para consultar ocupacion
    public synchronized int getEnTramoAzul() {
        return enTramoAzul;
    }

    public synchronized int getEnTramoVerde() {
        return enTramoVerde;
    }
}