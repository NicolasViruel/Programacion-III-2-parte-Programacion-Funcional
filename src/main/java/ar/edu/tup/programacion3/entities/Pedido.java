package ar.edu.tup.programacion3.entities;

import ar.edu.tup.programacion3.enums.Estado;
import ar.edu.tup.programacion3.enums.FormaPago;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Pedido extends Base implements Calculable {

    private LocalDate fecha;
    private Estado estado;
    private Double total;
    private FormaPago formaPago;
    /** Asociación 1..m Usuario → Pedido */
    private Usuario usuario;
    private final List<DetallePedido> detalles = new ArrayList<>();

    public Pedido() {
        super();
        this.total = 0d;
    }

    public Pedido(Long id, LocalDate fecha, Usuario usuario, Estado estado, FormaPago formaPago) {
        super(id, false, null);
        this.fecha = fecha;
        this.usuario = usuario;
        this.estado = estado;
        this.formaPago = formaPago;
        this.total = 0d;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public FormaPago getFormaPago() {
        return formaPago;
    }

    public void setFormaPago(FormaPago formaPago) {
        this.formaPago = formaPago;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<DetallePedido> getDetalles() {
        return Collections.unmodifiableList(detalles);
    }

    /**
     * Agrega o fusiona cantidad si ya existe detalle del mismo producto.
     */
    public void addDetallePedido(int cantidad, Producto producto) {
        if (producto == null || cantidad <= 0) {
            return;
        }
        DetallePedido existente = findDetallePedidoByProducto(producto);
        if (existente != null) {
            existente.setCantidad(existente.getCantidad() + cantidad);
            existente.actualizarSubtotal();
        } else {
            DetallePedido detalle = new DetallePedido();
            detalle.setPedido(this);
            detalle.setProducto(producto);
            detalle.setCantidad(cantidad);
            detalle.actualizarSubtotal();
            detalles.add(detalle);
        }
        calcularTotal();
    }

    public DetallePedido findDetallePedidoByProducto(Producto producto) {
        return detalles.stream()
                .filter(d -> Objects.equals(d.getProducto(), producto))
                .findFirst()
                .orElse(null);
    }

    public void deleteDetallePedidoByProducto(Producto producto) {
        DetallePedido detalle = findDetallePedidoByProducto(producto);
        if (detalle != null) {
            detalles.remove(detalle);
            detalle.setPedido(null);
            calcularTotal();
        }
    }

    /**
     * Eecalcula y asigna {@code total} con Streams (suma de subtotales).
     */
    @Override
    public void calcularTotal() {
        detalles.forEach(DetallePedido::actualizarSubtotal);
        this.total = detalles.stream()
                .mapToDouble(d -> d.getSubtotal() != null ? d.getSubtotal() : 0d)
                .sum();
    }

    /** Suma de unidades en todas las líneas. */
    public int calcularCantidadItems() {
        return detalles.stream()
                .mapToInt(DetallePedido::getCantidad)
                .sum();
    }

    public String resumenCantidadesPorProducto() {
        return detalles.stream()
                .map(d -> d.getCantidad() + " " + d.getProducto().getNombre())
                .collect(Collectors.joining(", "));
    }

    @Override
    public String toString() {
        return "Pedido{id=" + id + ", fecha=" + fecha + ", estado=" + estado
                + ", formaPago=" + formaPago + ", total=" + String.format("%.2f",
                total != null ? total : 0d) + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        Pedido pedido = (Pedido) o;
        return Objects.equals(fecha, pedido.fecha)
                && Objects.equals(usuario, pedido.usuario)
                && estado == pedido.estado
                && formaPago == pedido.formaPago;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), fecha, usuario, estado, formaPago);
    }
}
