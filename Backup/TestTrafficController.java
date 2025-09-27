public class TestTrafficController {
    public static void main(String[] args) {
        TrafficController tc = new TrafficController();

        // Probamos tramo azul (limite 4): lanzamos 8 "robots" que intentan entrar
        for (int i = 0; i < 8; i++) {
            final int id = i;
            new Thread(() -> {
                try {
                    tc.entrarTramoAzul();
                    System.out.println("AZUL: Robot " + id + " ENTRO. Ocup = " + tc.getEnTramoAzul());
                    // simula tiempo dentro del tramo
                    Thread.sleep(1000);
                    tc.salirTramoAzul();
                    System.out.println("AZUL: Robot " + id + " SALIO. Ocup = " + tc.getEnTramoAzul());
                } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }).start();
        }

        // Pequeña espera para separar tests
        try { Thread.sleep(3000); } catch (InterruptedException e) {}

        // Probamos tramo verde (limite 6): lanzamos 10 "robots"
        for (int i = 0; i < 10; i++) {
            final int id = i;
            new Thread(() -> {
                try {
                    tc.entrarTramoVerde();
                    System.out.println("VERDE: Robot " + id + " ENTRO. Ocup = " + tc.getEnTramoVerde());
                    Thread.sleep(700);
                    tc.salirTramoVerde();
                    System.out.println("VERDE: Robot " + id + " SALIO. Ocup = " + tc.getEnTramoVerde());
                } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            }).start();
        }
    }
}