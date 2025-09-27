public class GlobalCounters {
    private int deliveredBlue = 0;
    private int deliveredGreen = 0;
    private final int TARGET = 500;

    public synchronized void addAzul(int amount) {
        deliveredBlue += amount;
    }

    public synchronized void addVerde(int amount) {
        deliveredGreen += amount;
    }

    public synchronized boolean zoneFinishedBlue() {
        return deliveredBlue >= TARGET;
    }

    public synchronized boolean zoneFinishedGreen() {
        return deliveredGreen >= TARGET;
    }

    public synchronized int getAzul() {
        return deliveredBlue;
    }

    public synchronized int getVerde() {
        return deliveredGreen;
    }
}