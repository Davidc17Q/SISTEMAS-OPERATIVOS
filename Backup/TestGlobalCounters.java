public class TestGlobalCounters {
    public static void main(String[] args) {
        GlobalCounters gc = new GlobalCounters();

        // Simular entregas desde la zona azul
        gc.incrementDeliveredBlue(100);
        System.out.println("Azul entregados: " + gc.getBlue() + " ¿Terminado? " + gc.zoneFinishedBlue());

        gc.incrementDeliveredBlue(400);
        System.out.println("Azul entregados: " + gc.getBlue() + " ¿Terminado? " + gc.zoneFinishedBlue());

        // Simular entregas desde la zona verde
        gc.incrementDeliveredGreen(200);
        System.out.println("Verde entregados: " + gc.getGreen() + " ¿Terminado? " + gc.zoneFinishedGreen());

        gc.incrementDeliveredGreen(300);
        System.out.println("Verde entregados: " + gc.getGreen() + " ¿Terminado? " + gc.zoneFinishedGreen());
    }
}