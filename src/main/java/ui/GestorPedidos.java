
package ui;

import java.util.ArrayList;
import java.util.List;
import interfaces.*;
import model.*;

/**
 * Gestiona pedidos, historial y cancelaciones
 */
public class GestorPedidos {

    private List<Pedido> pedidos = new ArrayList<>();
    private List<String> historial = new ArrayList<>();

    // NO es sobrescritura: recibe la clase base (polimorfismo)
    public void agregarPedido(Pedido p) {
        pedidos.add(p);
    }

    public void despacharPedido(Pedido p) {
        p.mostrarResumen();
        System.out.println("Tiempo estimado: " + p.calcularTiempoEntrega() + " minutos");
        System.out.println("Pedido despachado correctamente.\n");

        historial.add(p.getClass().getSimpleName() + " #" + p.getIdPedido()
                + " - entregado por " + p.getRepartidor());
    }

    public void cancelarPedido(Pedido p) {
        if (p instanceof Cancelable) {
            System.out.println("Cancelando Pedido Express #" + p.getIdPedido() + "...");
            ((Cancelable) p).cancelarPedido();
            System.out.println("→ Pedido cancelado exitosamente.\n");
        } else {
            System.out.println("Este pedido no puede cancelarse.\n");
        }
    }

    public void mostrarHistorial() {
        System.out.println("Historial:");
        for (String h : historial) {
            System.out.println("- " + h);
        }
    }
}
