public class TurnManager {
    private int azulesEnMovimiento = 0;
    private int verdesEnMovimiento = 0;
    private boolean turnoAzul = true;
    private final int MAX_AZULES = 4;
    private final int MAX_VERDES = 6;
    
    // Contadores simples sin bloqueo complejo
    private int azulesCompletados = 0;
    private int verdesCompletados = 0;

    public synchronized void comenzarViajeAzul() throws InterruptedException {
        // Espera simple sin condiciones complejas
        while (azulesEnMovimiento >= MAX_AZULES) {
            wait(1000); // Timeout de 1 segundo
        }
        azulesEnMovimiento++;
        System.out.println("Azul " + azulesEnMovimiento + "/4 iniciado");
    }

    public synchronized void comenzarViajeVerde() throws InterruptedException {
        while (verdesEnMovimiento >= MAX_VERDES) {
            wait(1000);
        }
        verdesEnMovimiento++;
        System.out.println("Verde " + verdesEnMovimiento + "/6 iniciado");
    }

    public synchronized void robotAzulCompleto() {
        azulesEnMovimiento--;
        azulesCompletados++;
        System.out.println("Azul completado: " + azulesCompletados + "/28");
        notifyAll();
    }

    public synchronized void robotVerdeCompleto() {
        verdesEnMovimiento--;
        verdesCompletados++;
        System.out.println("Verde completado: " + verdesCompletados + "/28");
        notifyAll();
    }

    // ELIMINAR METODOS COMPLEJOS DE ESPERA
    public synchronized void esperarSiNecesarioAzul() throws InterruptedException {
        // Espera muy corta para evitar deadlock
        if (verdesEnMovimiento > 6) {
            wait(500);
        }
    }

    public synchronized void esperarSiNecesarioVerde() throws InterruptedException {
        if (azulesEnMovimiento > 4) {
            wait(500);
        }
    }
}