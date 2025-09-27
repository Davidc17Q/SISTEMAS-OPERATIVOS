import kareltherobot.*;
import java.awt.Color;

public class Transporter extends Robot implements Runnable {
    private int id;
    private PositionManager pm;
    private int[][] ruta;               
    private SegmentMonitor monitor; 
    private MonitorCuello26 cuello26;    
    private OneLaneBridge puente30, puente26, puente16, puente5, puente21;   
    private int direccionPuente;        // 1 = azul→verde, -1 = verde→azul

    private int street;
    private int avenue;

    public Transporter(int id, int street, int avenue, Direction dir,
                       PositionManager pm, int[][] ruta,
                       SegmentMonitor monitor, 
                       MonitorCuello26 cuello26,
                       OneLaneBridge puente30, OneLaneBridge puente26, OneLaneBridge puente16, OneLaneBridge puente5, OneLaneBridge puente21,
                       int direccionPuente, Color color) {
        super(street, avenue, dir, 0, color);
        this.id = id;
        this.pm = pm;
        this.ruta = ruta;
        this.monitor = monitor;
        this.puente30 = puente30;
        this.puente26 = puente26;
        this.puente16 = puente16;
        this.puente5 = puente5;
        this.cuello26 = cuello26;
        this.direccionPuente = direccionPuente;

        this.street = street;
        this.avenue = avenue;

        pm.occupyInitial(street, avenue);
    }

    @Override
    public void run() {
        try {
            followRoute(ruta);
            turnOff();
            System.out.println("Robot " + id + " apagado.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Seguir el arreglo de coordenadas
    private void followRoute(int[][] route) throws InterruptedException {
        for (int[] step : route) {
            moveTo(step[0], step[1]);
            // estación: 3 seg de espera
            Thread.sleep(3000);
        }
    }

    // Movimiento paso a paso hacia una coordenada
    private void moveTo(int targetStreet, int targetAvenue) throws InterruptedException {
        while (street != targetStreet || avenue != targetAvenue) {
            int nextStreet = street;
            int nextAvenue = avenue;

            // decidir siguiente casilla
            if (street < targetStreet) nextStreet++;
            else if (street > targetStreet) nextStreet--;
            else if (avenue < targetAvenue) nextAvenue++;
            else if (avenue > targetAvenue) nextAvenue--;

            // girar hacia la dirección correcta
            if (nextStreet > street) faceNorth();
            else if (nextStreet < street) faceSouth();
            else if (nextAvenue > avenue) faceEast();
            else if (nextAvenue < avenue) faceWest();

            // entrar a tramos congestionados
            if (isInTramoAzul(nextStreet, nextAvenue)) {
                monitor.entrar();
            }
            if (isInTramoVerde(nextStreet, nextAvenue)) {
                monitor.entrar();
            }

            // pedir turno a puentes
            if (isEntryToPuente30(street, avenue, nextStreet, nextAvenue)) {
                puente30.entrar(direccionPuente);
            }
            if (isEntryToPuente26(street, avenue, nextStreet, nextAvenue)) {
                puente26.entrar(direccionPuente);
            }
            if (isEntryToPuente16(street, avenue, nextStreet, nextAvenue)) {
                puente16.entrar(direccionPuente);
            }
            if (isEntryToPuente5(street, avenue, nextStreet, nextAvenue)) {
                puente5.entrar(direccionPuente);
            }
            if (isEntryToPuente21(street, avenue, nextStreet, nextAvenue)) {
                puente21.entrar(direccionPuente);
            }

            // cuello de botella en av.26
            if (street == 1 && avenue == 25 && nextStreet == 1 && nextAvenue == 26) {
                cuello26.entrarAzul();
            }
            if (street == 12 && avenue == 23) {
                cuello26.entrarVerde();
            }
            if (street == 12 && avenue == 27) {
                cuello26.salirVerde();
            }

            // reservar en PositionManager
            pm.reserveMove(street, avenue, nextStreet, nextAvenue);

            // avanzar
            move();
            street = nextStreet;
            avenue = nextAvenue;

            // liberar tramos al salir
            if (!isInTramoAzul(street, avenue) && !isInTramoVerde(street, avenue)) {
                monitor.salir();
            }

            // liberar puentes al salir
            if (isOnPuenteExit30(street, avenue)) {
                puente30.salir();
            }
            if (isOnPuenteExit26(street, avenue)) {
                puente26.salir();
            }
            if (isOnPuenteExit16(street, avenue)) {
                puente16.salir();
            }
            if (isOnPuenteExit5(street, avenue)) {
                puente5.salir();
            }
            if (isOnPuenteExit21(street, avenue)) {
                puente21.salir();
            }
        }
    }

    // Helpers de tramos
    private boolean isInTramoAzul(int s, int a) {
        return (s == 1 && a >= 12 && a <= 15);
    }

    private boolean isInTramoVerde(int s, int a) {
        return (s == 10 && a >= 24 && a <= 29);
    }

    // Helpers de puente 30
    private boolean isEntryToPuente30(int fromS, int fromA, int toS, int toA) {
        return ((fromA == 29 && toA == 30) && (fromS >= 1 && fromS <= 12));
    }
    private boolean isOnPuenteExit30(int s, int a) {
        return (a == 30 && (s == 12 || s == 10));
    }

    // Helpers de puente 26
    private boolean isEntryToPuente26(int fromS, int fromA, int toS, int toA) {
        return ((fromA == 25 && toA == 26) && (fromS == 1 || fromS == 2));
    }
    private boolean isOnPuenteExit26(int s, int a) {
        return (a == 26 && (s == 1 || s == 2));
    }

    // Helpers de puente 16
    private boolean isEntryToPuente16(int fromS, int fromA, int toS, int toA) {
        return ((fromA == 15 && toA == 16) && (fromS == 1 || fromS == 2));
    }
    private boolean isOnPuenteExit16(int s, int a) {
        return (a == 16 && (s == 1 || s == 2));
    }

    // Helpers de puente 5
    private boolean isEntryToPuente5(int fromS, int fromA, int toS, int toA) {
        return (fromS == 5 && fromA == 29 && toA == 30);
    }
    private boolean isOnPuenteExit5(int s, int a) {
        return (s == 5 && a == 30);
    }

    // Helpers de puente 21
    private boolean isEntryToPuente21(int fromS, int fromA, int toS, int toA) {
        return ((fromA == 21 && toA == 22) && (fromS == 1 || fromS == 2));
    }
    private boolean isOnPuenteExit21(int s, int a) {
        return (a == 21 && (s == 1 || s == 2));
    }

    // Orientaciones
    private void faceNorth() { while (!facingNorth()) turnLeft(); }
    private void faceSouth() { while (!facingSouth()) turnLeft(); }
    private void faceEast()  { while (!facingEast())  turnLeft(); }
    private void faceWest()  { while (!facingWest())  turnLeft(); }
}