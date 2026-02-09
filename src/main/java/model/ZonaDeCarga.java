/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.LinkedList;

/**
 *
 * @author camil
 */
/**
 * Representa una zona compartida donde se almacenan los pedidos
 * antes de ser retirados por los repartidores.
 * 
 * Actúa como recurso compartido en un escenario productor–consumidor.
 */
public class ZonaDeCarga {

    // Cola FIFO de pedidos
    private final LinkedList<Pedido> pedidos;

    // Evita imprimir múltiples veces el mensaje de zona vacía
    private boolean avisoZonaVacia = false;

    /**
     * Inicializa la zona de carga vacía.
     */
    public ZonaDeCarga() {
        this.pedidos = new LinkedList<>();
        System.out.println("[SISTEMA] Zona de carga inicializada");
    }

    /**
     * Agrega un pedido a la zona de carga.
     * Método sincronizado para evitar condiciones de carrera.
     */
    public synchronized void agregarPedido(Pedido p) {
        pedidos.add(p);
        System.out.println("[ZONA] Pedido #" + p.getIdPedido()
                + " agregado a Destino: " + p.getDireccionEntrega());
    }

    
    /**
     * Retira el primer pedido de la cola (FIFO).
     * Si no hay pedidos disponibles, retorna null.
     */
    public synchronized Pedido retirarPedido() {

        if (pedidos.isEmpty()) {

            // Mensaje mostrado solo una vez aunque existan múltiples hilos
            if (!avisoZonaVacia) {
                System.out.println("[ZONA] Zona de carga vacia - No hay mas pedidos");
                avisoZonaVacia = true;
            }
            return null;
        }

        return pedidos.removeFirst();
    }

    /**
     * Indica si la zona de carga se encuentra vacía.
     */
    public synchronized boolean estaVacia() {
        return pedidos.isEmpty();
    }
}
