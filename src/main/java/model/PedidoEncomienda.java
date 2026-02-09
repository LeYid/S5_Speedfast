
package model;

import interfaces.*;

/**
 * Pedido de Encomienda
 * Solo rastreable
 */
public class PedidoEncomienda extends Pedido implements Rastreable {

    public PedidoEncomienda(int idPedido, String direccionEntrega, double distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);
    }

    // 20 + 1.5 minutos por km
    @Override
    public int calcularTiempoEntrega() {
        return (int) (20 + Math.round(1.5 * distanciaKm));
    }

    @Override
    public void rastrearPedido() {
        System.out.println("Pedido Encomienda #" + idPedido + " en reparto.");
    }
}
