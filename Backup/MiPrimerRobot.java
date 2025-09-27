import kareltherobot.*;
import java.awt.Color;

public class MiPrimerRobot implements Directions {
    public static void main(String[] args) {
        // Cargar el mundo (asegúrate de tener este archivo en la carpeta correcta)
        World.readWorld("intento1.kwld"); 
        World.setVisible(true);
        World.setDelay(0); // 0 ms de retardo → máxima velocidad


        // Controlador de tráfico
        TrafficController controller = new TrafficController();

        int count = 0;
        for (int row = 1; row <= 4; row++) {           // Calles 1 a 4
            for (int col = 1; col <= 7; col++) {       // Avenidas 1 a 7
                if (count < 28) {
                    BusRobot azul = new BusRobot(
                        row,          // calle
                        col,          // avenida
                        East,         // dirección
                        0, 
                        Color.blue, 
                        controller, 
                        true
                    );
                    new Thread(azul).start();
                    count++;
                }
            }
        }

        // ---- Zona Verde (otro bloque 4x7 → 28 robots) ----
        count = 0;
        for (int row = 13; row <= 16; row++) {          // Calles 9 a 12
            for (int col = 23; col <= 29; col++) {     // Avenidas 23 a 29
                if (count < 28) {
                    BusRobot verde = new BusRobot(
                        row, 
                        col, 
                        West, 
                        0, 
                        Color.green, 
                        controller, 
                        false
                    );
                    new Thread(verde).start();
                    count++;
                }
            }
        }
    }
}