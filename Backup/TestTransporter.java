import kareltherobot.*;

public class TestTransporter implements Directions {
    public static void main(String[] args) {
        // 1. Cargar el mundo
        World.readWorld("intento1.kwld");
        World.setVisible(true);
        World.setDelay(10);

        // 2. Objetos compartidos
        PositionManager pm = new PositionManager(40, 40); // ajusta si tu mundo es más grande
        GlobalCounters counters = new GlobalCounters();

        // 3. Definir una ruta de prueba (del origen azul hacia el destino)
        // Ajusta estos números a las coordenadas reales de tu mundo
        int[][] routeBlue = {
            {1,30},  // ir hasta la avenida 30
            {12,30}  // subir hasta la calle 12
        };

        // 4. Crear un robot transportador en la zona azul
        Transporter t1 = new Transporter(
            0,          // id
            1, 7,       // posición inicial (Calle 1, Avenida 7)
            East,       // orientación inicial
            1,          // lado azul
            pm,
            counters,
            routeBlue
        );

        // 5. Lanzar en un hilo
        new Thread(t1).start();
    }
}