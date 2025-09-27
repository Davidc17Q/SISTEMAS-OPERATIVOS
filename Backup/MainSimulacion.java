import kareltherobot.*;
import java.awt.Color;

public class MainSimulacion implements Directions {
    public static void main(String[] args) {
        World.readWorld("intento1.kwld");
        World.setVisible(true);
        World.setDelay(10); // Reducir delay para más fluidez

        PositionManager pm = new PositionManager(100, 100);
        SegmentMonitor tramoAzul = new SegmentMonitor(4);
        SegmentMonitor tramoVerde = new SegmentMonitor(6);
        MonitorCuello26 cuello26 = new MonitorCuello26();

        OneLaneBridge puente30 = new OneLaneBridge();
        OneLaneBridge puente26 = new OneLaneBridge();
        OneLaneBridge puente16 = new OneLaneBridge();
        OneLaneBridge puente5 = new OneLaneBridge();
        OneLaneBridge puente21 = new OneLaneBridge();

        TurnManager turnManager = new TurnManager();

        // LANZAR ROBOTS EN GRUPOS PEQUEÑOS
        lanzarRobotsAzules(pm, tramoAzul, cuello26, puente30, puente26, puente16, puente5, puente21, turnManager);
        
        // Esperar a que los primeros azules avancen antes de lanzar verdes
        try { Thread.sleep(2000); } catch (InterruptedException e) {}
        
        lanzarRobotsVerdes(pm, tramoVerde, cuello26, puente30, puente26, puente16, puente5, puente21, turnManager);
    }

    private static void lanzarRobotsAzules(PositionManager pm, SegmentMonitor tramoAzul, 
                                         MonitorCuello26 cuello26, OneLaneBridge puente30, 
                                         OneLaneBridge puente26, OneLaneBridge puente16, 
                                         OneLaneBridge puente5, OneLaneBridge puente21,
                                         TurnManager turnManager) {
        new Thread(() -> {
            for (int i = 0; i < 28; i++) {
                int[][] ruta = (i % 2 == 0) ? Rutas.rutaAzulRapida : Rutas.rutaAzulLarga;
                
                Transporter robot = new Transporter(
                    i, 1, 7, Directions.East, pm, ruta, tramoAzul, cuello26,
                    puente30, puente26, puente16, puente5, puente21,
                    +1, Color.BLUE, turnManager
                );
                
                new Thread(robot).start();
                
                try { 
                    // Espaciar más el lanzamiento de robots
                    Thread.sleep(500); 
                } catch (InterruptedException e) {}
            }
        }).start();
    }

    private static void lanzarRobotsVerdes(PositionManager pm, SegmentMonitor tramoVerde,
                                         MonitorCuello26 cuello26, OneLaneBridge puente30,
                                         OneLaneBridge puente26, OneLaneBridge puente16,
                                         OneLaneBridge puente5, OneLaneBridge puente21,
                                         TurnManager turnManager) {
        new Thread(() -> {
            for (int i = 0; i < 28; i++) {
                int[][] ruta = (i % 2 == 0) ? Rutas.rutaVerdeRapida : Rutas.rutaVerdeLarga;
                
                Transporter robot = new Transporter(
                    100 + i, 12, 23, Directions.East, pm, ruta, tramoVerde, cuello26,
                    puente30, puente26, puente16, puente5, puente21,
                    -1, Color.GREEN, turnManager
                );
                
                new Thread(robot).start();
                
                try { 
                    Thread.sleep(500); 
                } catch (InterruptedException e) {}
            }
        }).start();
    }
}