import kareltherobot.*;
import java.awt.Color;

public class Main implements Directions {
    public static void main(String[] args) {
        World.readWorld("intento1.kwld");
        World.setVisible(true);
        World.setDelay(20);

        PositionManager pm = new PositionManager(100, 100);

        SegmentMonitor tramoAzul = new SegmentMonitor(4);
        SegmentMonitor tramoVerde = new SegmentMonitor(6);
        MonitorCuello26 cuello26 = new MonitorCuello26();

        // Puentes
        OneLaneBridge puente30 = new OneLaneBridge();
        OneLaneBridge puente26 = new OneLaneBridge();
        OneLaneBridge puente16 = new OneLaneBridge();
        OneLaneBridge puente5 = new OneLaneBridge();
        OneLaneBridge puente21 = new OneLaneBridge();

        // lanzar robots azules
        int numAzules = 28;
        for (int i = 0; i < numAzules; i++) {
            int s = 1;
            int a = 7;
            int[][] ruta = (i % 2 == 0) ? Rutas.rutaAzulRapida : Rutas.rutaAzulLarga;

            Transporter r = new Transporter(
                i, s, a, Directions.East,
                pm, ruta, tramoAzul, cuello26,
                puente30, puente26, puente16, puente5, puente21,
                +1, Color.BLUE
            );

            Thread t = new Thread(r);
            t.start();
            try { Thread.sleep(300); } catch (InterruptedException e) { e.printStackTrace(); }
        }

        // lanzar robots verdes
        int numVerdes = 28;
        for (int i = 0; i < numVerdes; i++) {
            int s = 12;
            int a = 23;
            int[][] ruta = (i % 2 == 0) ? Rutas.rutaVerdeRapida : Rutas.rutaVerdeLarga;

            Transporter r = new Transporter(
                100 + i, s, a, Directions.East,
                pm, ruta, tramoVerde, cuello26,
                puente30, puente26, puente16, puente5, puente21,
                -1, Color.GREEN
            );

            Thread t = new Thread(r);
            t.start();
            try { Thread.sleep(300); } catch (InterruptedException e) { e.printStackTrace(); }
        }
    }
}