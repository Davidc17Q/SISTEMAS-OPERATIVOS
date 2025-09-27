import kareltherobot.*;

public class TestTransporterAzul28 {
    public static void main(String[] args) {
        // Mundo
        World.readWorld("intento1.kwld");
        World.setVisible(true);
        World.setDelay(20);

        // Controladores
        PositionManager pm = new PositionManager(100,100);
        SegmentMonitor tramoAzul = new SegmentMonitor(4);
        OneLaneBridge puente = new OneLaneBridge();

        // Ruta rápida azul (simplificada)
        int[][] rutaAzulLarga = {
           {1,7},{1,8},{1,9},{1,10},{1,11},           // hasta (1,11)
           {2,11},{3,11},{4,11},{5,11},{6,11},{7,11},
           {8,11},{9,11},{10,11},{11,11},             // hasta (11,11)
           {11,10},{11,9},{11,8},                     // hasta (11,8)
           {12,8},{13,8},{14,8},                      // hasta (14,8)
           {14,9},{14,10},{14,11},{14,12},{14,13},{14,14},{14,15},{14,16}, // hasta (14,16)
           {13,16},{12,16},{11,16},{10,16},           // hasta (10,16)
           {10,15},{10,14},{10,13},                   // hasta (10,13)
           {9,13},{8,13},{7,13},{6,13},{5,13},        // hasta (5,13)
           {5,14},{5,15},{5,16},{5,17},{5,18},{5,19},{5,20}, // hasta (5,20)
           {6,20},{7,20},{8,20},{9,20},{10,20},       // hasta (10,20)
           {10,21},{10,22},{10,23},{10,24},{10,25},{10,26},
           {10,27},{10,28},{10,29},{10,30},           // hasta (10,30)
           {11,30}, {12,30}
        };

        int numRobots = 28;
        Transporter[] robots = new Transporter[numRobots];
        Thread[] threads = new Thread[numRobots];

        for (int i = 0; i < numRobots; i++) {
            // todos arrancan en (1,7) para esta demo, puedes variar si quieres
            int s = 1;
            int a = 7;

            robots[i] = new Transporter(
                i, s, a, Directions.East,
                pm,
                rutaAzulLarga,
                tramoAzul,   // monitor del tramo azul
                puente,      // puente pare-siga
                1            // dirección azul->verde
            );

            threads[i] = new Thread(robots[i]);
            threads[i].start();

            // Retraso para que no se monten todos encima al iniciar
            try { Thread.sleep(300); } catch (InterruptedException e) {}
        }

        // esperar a que todos terminen
        for (Thread t : threads) {
            try { t.join(); } catch (InterruptedException e) {}
        }

        System.out.println("Simulación terminada.");
    }
}