
package model;

import interfaces.*;

/**
 * Pedido Express
 * Es cancelable y rastreable
 */
public class PedidoExpress extends Pedido implements Cancelable, Rastreable {

    public PedidoExpress(int idPedido, String direccionEntrega, double distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);
    }

    // Tiempo base 10 min + 5 si supera 5 km
    @Override
    public int calcularTiempoEntrega() {
        int tiempo = 10;
        if (distanciaKm > 5) {
            tiempo += 5;
        }
        return tiempo;
    }

    @Override
    public boolean cancelarPedido() {
        return true;
    }

    @Override
    public void rastrearPedido() {
        System.out.println("Pedido Express #" + idPedido + " en camino.");
    }
}
