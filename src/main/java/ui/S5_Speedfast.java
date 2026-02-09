
package ui;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import model.*;

/**
 * Clase principal que inicializa el sistema
 * y coordina la ejecución concurrente de los repartidores.
 */
public class S5_Speedfast {

    public static void main(String[] args) {

        
        // Titulo para mostrar por consola
        System.out.println("=======================================");
        System.out.println("     SISTEMA DE REPARTOS SPEEDFAST");
        System.out.println("=======================================\n");

        
        // Recurso compartido entre los hilos
        ZonaDeCarga zonaDeCarga = new ZonaDeCarga();
        
       
        // Creación de pedidos (polimorfismo)
        Pedido p1 = new PedidoComida(101, "Las Condes 456", 3);
        Pedido p2 = new PedidoEncomienda(102, "Av. Santa Rosa 567", 7);
        Pedido p3 = new PedidoExpress(103, "Providencia 123", 4);
        Pedido p4 = new PedidoComida(104, "La Reina 890", 2);
        Pedido p5 = new PedidoEncomienda(105, "Macul 321", 6);

        // Carga inicial de pedidos
        zonaDeCarga.agregarPedido(p1);
        zonaDeCarga.agregarPedido(p2);
        zonaDeCarga.agregarPedido(p3);
        zonaDeCarga.agregarPedido(p4);
        zonaDeCarga.agregarPedido(p5);

        // Creación de repartidores (hilos)
        Repartidor r1 = new Repartidor("Daniela Tapia", zonaDeCarga);
        Repartidor r2 = new Repartidor("Carlos Soto", zonaDeCarga);
        Repartidor r3 = new Repartidor("Luis Diaz", zonaDeCarga);

        // ExecutorService para gestionar concurrencia
        ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.submit(r1);
        executor.submit(r2);
        executor.submit(r3);

        executor.shutdown();

        try {
            // Espera a que todos los hilos finalicen
            if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
                System.out.println("[SISTEMA] Tiempo agotado. Forzando cierre...");
                executor.shutdownNow();
            } else {
                System.out.println("[SISTEMA] Todas los pedidos fueron entregados correctamente");
            }
        } catch (InterruptedException e) {
            System.out.println("[SISTEMA] Hilo principal interrumpido");
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
    
        // Separamos las palabras de la clase para que se vea legible
        public static void mostrarPedido(String repartidor,
                                          Pedido pedido,
                                          int tiempo,
                                          String estado) {

            String titulo = pedido.getClass()
                                  .getSimpleName()
                                  .replaceAll("([a-z])([A-Z])", "$1 $2")
                                  .toUpperCase();

            System.out.println("========== " + titulo + " ==========");
            System.out.println("Repartidor: " + repartidor);
            System.out.println("Pedido: " + pedido);
            System.out.println("Tiempo estimado: " + tiempo + " min");
            System.out.println("Estado: " + estado);
            System.out.println("====================================\n");
    }
}

