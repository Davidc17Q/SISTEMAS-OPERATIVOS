public class TestPositionManager {
    public static void main(String[] args) {
        // Creamos un mapa de 10x10 (puede ser cualquier tamaño de prueba)
        PositionManager pm = new PositionManager(10, 10);

        // Creamos 2 "robots de prueba"
        FakeRobot r1 = new FakeRobot("R1", 1, 1, pm);
        FakeRobot r2 = new FakeRobot("R2", 1, 2, pm);

        // Marcamos sus posiciones iniciales en el mapa
        pm.occupyInitial(1, 1);
        pm.occupyInitial(1, 2);

        // Cada robot intentará moverse a (1,3)
        new Thread(() -> r1.tryMove(1, 1, 1, 3)).start();
        new Thread(() -> r2.tryMove(1, 2, 1, 3)).start();
    }
}

// Clase auxiliar FakeRobot solo para probar PositionManager (no es un Transporter real)
class FakeRobot {
    private String name;
    private int street, avenue;
    private PositionManager pm;

    public FakeRobot(String name, int s, int a, PositionManager pm) {
        this.name = name;
        this.street = s;
        this.avenue = a;
        this.pm = pm;
    }

    public void tryMove(int fromS, int fromA, int toS, int toA) {
        try {
            System.out.println(name + " intentando moverse a (" + toS + "," + toA + ")");
            pm.moveTo(new FakeTransporter(this), fromS, fromA, toS, toA);
            System.out.println(name + " llegó a (" + toS + "," + toA + ")");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Métodos para actualizar posición
    public void setPosition(int s, int a) {
        this.street = s;
        this.avenue = a;
    }

    public void simpleMove() {
        // En este test no hay mundo gráfico, así que solo imprimimos
        System.out.println(name + " se movió físicamente.");
    }

    // Clase fake que extiende el stub Transporter para que compile
private class FakeTransporter extends Transporter {
    private FakeRobot fr;
    public FakeTransporter(FakeRobot fr) { this.fr = fr; }
    @Override
    public void simpleMove() { fr.simpleMove(); }
    @Override
    public void setPosition(int s, int a) { fr.setPosition(s,a); }
}

// Stub para que PositionManager compile sin el Transporter real todavía
abstract class TransporterStub {
    public abstract void simpleMove();
    public abstract void setPosition(int s, int a);
}
}