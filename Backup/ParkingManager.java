public class ParkingManager {
    private final boolean[][] occupied;
    private final int maxS, maxA;

    public ParkingManager(int maxStreet, int maxAvenue) {
        this.maxS = maxStreet;
        this.maxA = maxA;
        occupied = new boolean[maxStreet + 1][maxAvenue + 1];
    }

    public synchronized boolean reserveSpot(int s, int a) {
        if (s < 1 || a < 1 || s > maxS || a > maxA) return false;
        if (!occupied[s][a]) {
            occupied[s][a] = true;
            return true;
        }
        return false;
    }

    public synchronized void waitAndReserve(int s, int a) throws InterruptedException {
        while (!reserveSpot(s, a)) {
            wait();
        }
    }

    public synchronized void freeSpot(int s, int a) {
        if (s < 1 || a < 1 || s > maxS || a > maxA) return;
        occupied[s][a] = false;
        notifyAll();
    }
}