package ar.edu.tup.programacion3.entities;

import java.util.Objects;


public class DetallePedido {

    private int cantidad;
    private Double subtotal;
    private Producto producto;
    private Pedido pedido;

    public DetallePedido() {
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public void actualizarSubtotal() {
        if (producto != null && producto.getPrecio() != null) {
            this.subtotal = producto.getPrecio() * cantidad;
        } else {
            this.subtotal = 0d;
        }
    }

    @Override
    public String toString() {
        String nombreProducto = producto != null ? producto.getNombre() : "—";
        return cantidad + " x " + nombreProducto + " (subtotal: " + String.format("%.2f",
                subtotal != null ? subtotal : 0d) + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DetallePedido that = (DetallePedido) o;
        return cantidad == that.cantidad
                && Objects.equals(subtotal, that.subtotal)
                && Objects.equals(producto, that.producto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cantidad, subtotal, producto);
    }
}
