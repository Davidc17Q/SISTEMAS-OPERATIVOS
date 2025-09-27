import kareltherobot.*;

public class TestTransporterVerde28 {
    public static void main(String[] args) {
        // Mundo
        World.readWorld("intento1.kwld");
        World.setVisible(true);
        World.setDelay(20);

        // Controladores
        PositionManager pm = new PositionManager(100,100);
        SegmentMonitor tramoVerde = new SegmentMonitor(6);
        OneLaneBridge puente = new OneLaneBridge();

        int[][] rutaVerdeLarga = {
           {12,23},{11,23},                          // hasta (11,23)
           {11,22},{11,21},{11,20},                  // hasta (11,20)
           {12,20},{13,20},{14,20},{15,20},{16,20},{17,20},{18,20},{19,20}, // ↓ hasta (19,20)
           {19,19},{19,18},                          // hasta (19,18)
           {18,18},{17,18},{16,18},{15,18},          // hasta (15,18)
           {15,17},{15,16},{15,15},{15,14},{15,13},{15,12},
           {15,11},{15,10},{15,9},{15,8},{15,7},{15,6},
           {15,5},{15,4},{15,3},{15,2},{15,1},       // hasta (15,1)
           {14,1},{13,1},{12,1},{11,1},{10,1},       // hasta (10,1)
           {10,2},{10,3},{10,4},{10,5},{10,6},{10,7},{10,8},{10,9},{10,10}, // hasta (10,10)
           {9,10},{8,10},{7,10},{6,10},{5,10},{4,10},{3,10}, // hasta (3,10)
           {2,10},
           {2,9}
        };


        int numRobots = 28;
        Transporter[] robots = new Transporter[numRobots];
        Thread[] threads = new Thread[numRobots];

        for (int i = 0; i < numRobots; i++) {
            // todos arrancan en (12,23) para esta demo
            int s = 12;
            int a = 23;

            robots[i] = new Transporter(
                i, s, a, Directions.East,  // dirección inicial este
                pm,
                rutaVerdeLarga,
                tramoVerde,   // monitor tramo verde
                puente,       // puente pare-siga
                -1            // dirección verde->azul
            );

            threads[i] = new Thread(robots[i]);
            threads[i].start();

            // Retraso entre robots
            try { Thread.sleep(300); } catch (InterruptedException e) {}
        }

        // esperar a que todos terminen
        for (Thread t : threads) {
            try { t.join(); } catch (InterruptedException e) {}
        }

        System.out.println("Simulación verde terminada.");
    }
}