public class OneLaneBridge {
    private int direccionActual = 0; // 1 = azul->verde, -1 = verde->azul
    private int enPuente = 0;
    private final int MAX_GRUPO = 4;

    public synchronized void entrar(int direccion) throws InterruptedException {
        while ((direccionActual != 0 && direccionActual != direccion) ||
               (direccionActual == direccion && enPuente >= MAX_GRUPO)) {
            wait();
        }
        direccionActual = direccion;
        enPuente++;
    }

    public synchronized void salir() {
        enPuente--;
        if (enPuente == 0) direccionActual = 0;
        notifyAll();
    }
}