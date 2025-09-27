import java.util.HashMap;
import java.util.Map;

public class BatchController {
    private final Map<String, Integer> counts = new HashMap<>();
    private final Map<String, Integer> sides = new HashMap<>();
    private final Map<String, Integer> limits = new HashMap<>();

    public BatchController() {
        limits.put("TRAMO_AZUL", 4);   // tanda de 4
        limits.put("TRAMO_VERDE", 6);  // tanda de 6
        limits.put("PUENTE_16", 6);    
        limits.put("PUENTE_21", 6);    
        limits.put("PUENTE_26", 6);    
        limits.put("PUENTE_29", 4);    
        limits.put("PUENTE_5", 6);     
    }

    // Intentar entrar sin bloquear
    public synchronized boolean tryEnterNow(String id, int side) {
        int currentSide = sides.getOrDefault(id, 0);
        int count = counts.getOrDefault(id, 0);
        int limit = limits.getOrDefault(id, 4);

        if (currentSide == 0 || currentSide == side) {
            if (count < limit) return true;
        }
        return false;
    }

    // Entrar bloqueando hasta turno
    public synchronized void enterPoint(String id, int side) throws InterruptedException {
        int limit = limits.getOrDefault(id, 4);
        while (true) {
            int currentSide = sides.getOrDefault(id, 0);
            int count = counts.getOrDefault(id, 0);

            if ((currentSide == 0 || currentSide == side) && count < limit) {
                sides.put(id, side);
                counts.put(id, count + 1);
                return;
            }
            wait();
        }
    }

    // Salir del punto
    public synchronized void exitPoint(String id) {
        int count = counts.getOrDefault(id, 0);
        if (count > 0) {
            count--;
            counts.put(id, count);
            if (count == 0) {
                sides.put(id, 0);
            }
        }
        notifyAll();
    }
}