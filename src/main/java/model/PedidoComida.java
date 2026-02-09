
package model;

import interfaces.*;

/**
 * Pedido de Comida
 * Solo rastreable
 */
public class PedidoComida extends Pedido implements Rastreable {

    public PedidoComida(int idPedido, String direccionEntrega, double distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);
    }

    // 15 + 2 minutos por km
    @Override
    public int calcularTiempoEntrega() {
        return (int) (15 + 2 * distanciaKm);
    }

    @Override
    public void rastrearPedido() {
        System.out.println("Pedido Comida #" + idPedido + " siendo preparado.");
    }
}
