
package model;

/**
 * Enum que representa los posibles estados de un pedido.
 * 
 * DESPACHADO indica que el pedido fue ENTREGADO al cliente
 * y su ciclo de vida ha finalizado.
 */
public enum EstadoPedido {

    // Pedido creado y pendiente de entrega
    CREADO,

    // Pedido entregado al cliente (proceso finalizado)
    DESPACHADO,

    // Pedido cancelado antes de ser entregado
    CANCELADO
}
