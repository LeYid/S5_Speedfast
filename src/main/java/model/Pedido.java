
package model;

/**
 * Clase abstracta Pedido
 * Define la estructura base de todos los pedidos
 */
public abstract class Pedido {

    protected int idPedido;
    protected String direccionEntrega;
    protected double distanciaKm;
    protected String repartidor;
    protected EstadoPedido estado = EstadoPedido.CREADO;

    public Pedido(int idPedido, String direccionEntrega, double distanciaKm) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.distanciaKm = distanciaKm;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void asignarRepartidor(String nombre) {
        this.repartidor = nombre;
    }

    public String getRepartidor() {
        return repartidor;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public EstadoPedido getEstado() {
        return estado;
    }
    
    
    public void mostrarResumen() {
        System.out.println("Pedido #" + idPedido);
        System.out.println("Direccion: " + direccionEntrega);
        System.out.println("Distancia: " + distanciaKm + " km");
        System.out.println("Repartidor asignado: " + repartidor);
    }

    // Método abstracto: cada tipo de pedido calcula su tiempo
    public abstract int calcularTiempoEntrega();

        @Override
    public String toString() {
        return getTipoPedidoLegible()
                + " [ID = " + idPedido
                + ", Direccion = " + direccionEntrega
                + ", Estado = " + estado + "]";
    }
    
    public String getTipoPedidoLegible() {
        return getClass().getSimpleName()
                .replaceAll("([a-z])([A-Z])", "$1 $2")
                .toUpperCase();
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }
    
}
