public class TestSegment {
    public static void main(String[] args) {
        // Cambia el número según el tramo que quieras probar
        SegmentMonitor tramo = new SegmentMonitor(4); // Azul (límite 4)
        // SegmentMonitor tramo = new SegmentMonitor(6); // Verde (límite 6)

        for (int i = 0; i < 10; i++) {
            int id = i;
            new Thread(() -> {
                try {
                    tramo.entrar();
                    System.out.println("Robot " + id + " entrando. Ocupacion = " + tramo.getOcupacion());
                    Thread.sleep(1000);
                    tramo.salir();
                    System.out.println("Robot " + id + " salio. Ocupacion = " + tramo.getOcupacion());
                } catch (InterruptedException e) { }
            }).start();
        }
    }
}