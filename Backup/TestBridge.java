public class TestBridge {
    public static void main(String[] args) {
        OneLaneBridge puente = new OneLaneBridge();

        // Crear robots simulados con threads
        for (int i = 0; i < 10; i++) {
            int id = i;
            int dir = (i % 2 == 0) ? 1 : -1; // unos van a la derecha, otros a la izquierda
            new Thread(() -> {
                try {
                    puente.entrar(dir);
                    System.out.println("Robot " + id + " pasando en dir " + dir);
                    Thread.sleep(1000); // simula el tiempo de cruzar
                    puente.salir();
                    System.out.println("Robot " + id + " salio");
                } catch (InterruptedException e) { }
            }).start();
        }
    }
}