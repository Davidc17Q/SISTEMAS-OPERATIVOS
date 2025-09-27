public class StartBarrier {
    private final int total;
    private int count = 0;

    public StartBarrier(int total) {
        this.total = total;
    }

    public synchronized void await() throws InterruptedException {
        count++;
        if (count < total) {
            wait();
        } else {
            notifyAll();
        }
    }
}