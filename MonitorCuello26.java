public class MonitorCuello26 {
    private int verdesEnZona = 0;   // cuántos verdes están entre av.23–26 o en el puente
    private int azulesEsperando = 0;

    // llamado por robots verdes al entrar a la zona (ej: av.24–26 o puente 26)
    public synchronized void entrarVerde() throws InterruptedException {
        verdesEnZona++;
    }

    // llamado por robots verdes al salir de la zona (ej: av.27 o más adelante)
    public synchronized void salirVerde() {
        verdesEnZona--;
        if (verdesEnZona < 0) verdesEnZona = 0; // seguridad
        notifyAll(); // despertar a los azules que estaban esperando
    }

    // llamado por robots azules antes de pasar de (1,25) → (1,26)
    public synchronized void entrarAzul() throws InterruptedException {
        azulesEsperando++;
        while (verdesEnZona > 0) {
            wait(); // esperar a que no haya verdes en la zona
        }
        azulesEsperando--;
    }
}