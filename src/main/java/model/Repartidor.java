
package model;
/**
 * Representa un repartidor que opera como un hilo independiente.
 * Cada repartidor consume pedidos desde la zona de carga.
 */
public class Repartidor implements Runnable {

    private final String nombre;
    private final ZonaDeCarga zonaDeCarga;

    public Repartidor(String nombre, ZonaDeCarga zonaDeCarga) {
        this.nombre = nombre;
        this.zonaDeCarga = zonaDeCarga;
    }

    /**
     * Método ejecutado por el hilo.
     * Retira pedidos hasta que la zona de carga queda vacía.
     */
    @Override
    public void run() {

        while (true) {

            // Retiro de pedido desde recurso compartido
            Pedido pedido = zonaDeCarga.retirarPedido();

            // Si no hay pedidos disponibles, finaliza el hilo
            if (pedido == null) {
                log("No hay mas pedidos. Finalizando.");
                break;
            }

            // Asignación del repartidor y cambio de estado
            pedido.asignarRepartidor(nombre);
            pedido.setEstado(EstadoPedido.DESPACHADO);

            log("Retirando " + pedido);

            try {
                // Simulación del tiempo de entrega
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }

            log("Pedido entregado: " + pedido);
        }
    }

    /**
     * Centraliza el formato de salida por consola
     * para mejorar la legibilidad del sistema concurrente.
     */
    private void log(String mensaje) {
        System.out.println("[REPARTIDOR] " + nombre + " => " + mensaje);
    }
}
