public class PositionManager {
    private final boolean[][] occupied;
    private final int maxStreet, maxAvenue;

    public PositionManager(int maxStreet, int maxAvenue) {
        this.maxStreet = maxStreet;
        this.maxAvenue = maxAvenue;
        occupied = new boolean[maxStreet + 1][maxAvenue + 1];
    }

    public synchronized void occupyInitial(int street, int avenue) {
        checkBounds(street, avenue);
        occupied[street][avenue] = true;
    }

    public synchronized void reserveMove(int fromS, int fromA, int toS, int toA) throws InterruptedException {
        checkBounds(toS, toA);
        while (occupied[toS][toA]) {
            wait();
        }
        occupied[toS][toA] = true;
        occupied[fromS][fromA] = false;
        notifyAll();
    }

    private void checkBounds(int street, int avenue) {
        if (street < 1 || avenue < 1 || street > maxStreet || avenue > maxAvenue) {
            throw new IllegalArgumentException("Fuera de rango: " + street + "," + avenue);
        }
    }
}