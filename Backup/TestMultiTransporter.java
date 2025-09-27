import kareltherobot.*;

public class TestMultiTransporter implements Directions {
    public static void main(String[] args) {
        // 1. Cargar el mundo
        World.readWorld("intento1.kwld");
        World.setVisible(true);
        World.setDelay(20);

        // 2. Objetos compartidos
        PositionManager pm = new PositionManager(40, 40);
        GlobalCounters counters = new GlobalCounters();

        // 3. Definir la ruta azul rápida (ajusta a tu mapa)
        int[][] routeBlue = {
            {1,30},   // ir por la avenida 30
            {12,30}   // subir hasta la calle 12
        };

        // 4. Crear varios transportadores azules
        Transporter[] robots = new Transporter[3];
        for (int i = 0; i < robots.length; i++) {
            robots[i] = new Transporter(
                i,            // id
                1, 4 + i,     // misma calle, pero distintas avenidas (1,4), (1,5), (1,6)
                East,         // orientación inicial
                1,            // lado azul
                pm,
                counters,
                routeBlue
            );
            new Thread(robots[i]).start();
        }
    }
}