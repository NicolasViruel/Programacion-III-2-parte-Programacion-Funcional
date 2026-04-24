package ar.edu.tup.programacion3.entities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Categoria extends Base {

    private String nombre;
    private String descripcion;
    private final List<Producto> productos = new ArrayList<>();

    public Categoria() {
        super();
    }

    public Categoria(Long id, String nombre, String descripcion) {
        super(id, false, null);
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }

    void anexarProducto(Producto producto) {
        if (producto != null && !productos.contains(producto)) {
            productos.add(producto);
        }
    }

    void desanexarProducto(Producto producto) {
        productos.remove(producto);
    }

    public void agregarProducto(Producto producto) {
        if (producto != null) {
            producto.setCategoria(this);
        }
    }

    public void quitarProducto(Producto producto) {
        if (producto != null) {
            producto.setCategoria(null);
        }
    }

    @Override
    public String toString() {
        return "Categoria{id=" + id + ", nombre='" + nombre + "'}";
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
        Categoria categoria = (Categoria) o;
        return Objects.equals(nombre, categoria.nombre)
                && Objects.equals(descripcion, categoria.descripcion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), nombre, descripcion);
    }
}
