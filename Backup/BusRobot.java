import kareltherobot.*; 
import java.awt.Color;

public class BusRobot extends Robot implements Runnable {
    private TrafficController controller;
    private boolean zonaAzul;

    public BusRobot(int street, int avenue, Direction dir, int beepers, 
                    Color c, TrafficController ctrl, boolean zonaAzul) {
        super(street, avenue, dir, beepers, c); // <-- aquí pasas el color
        this.controller = ctrl;
        this.zonaAzul = zonaAzul;
        World.setupThread(this);
    }


    @Override
    public void run() {
        try {
            if (zonaAzul) {
                irPorRutaAzul();
            } else {
                irPorRutaVerde();
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void irPorRutaAzul() throws InterruptedException {
        // Lógica de movimiento hasta el tramo controlado
        controller.entrarTramoAzul();
        // moverse por el tramo rápido
        controller.salirTramoAzul();
        // completar el recorrido hasta el destino
    }

    private void irPorRutaVerde() throws InterruptedException {
        controller.entrarTramoVerde();
        // moverse por el tramo rápido
        controller.salirTramoVerde();
    }
}
