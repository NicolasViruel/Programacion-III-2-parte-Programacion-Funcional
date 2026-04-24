package ar.edu.tup.programacion3;

import ar.edu.tup.programacion3.entities.Categoria;
import ar.edu.tup.programacion3.entities.Pedido;
import ar.edu.tup.programacion3.entities.Producto;
import ar.edu.tup.programacion3.entities.Usuario;
import ar.edu.tup.programacion3.enums.Estado;
import ar.edu.tup.programacion3.enums.FormaPago;
import ar.edu.tup.programacion3.enums.Rol;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * TP Programación funcional
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        List<Producto> catalogo = crearCatalogo();

        Usuario cliente = new Usuario(1L, "Ana", "Gomez", "ana.gomez@mail.com", "3814000000", "secreto", Rol.USUARIO);

        Producto pancho = buscarPorNombre(catalogo, "Pancho");
        Producto bebida = buscarPorNombre(catalogo, "Gaseosa cola");

        Pedido pedido = new Pedido(100L, LocalDate.now(), cliente, Estado.PENDIENTE, FormaPago.EFECTIVO);
        pedido.addDetallePedido(2, pancho);
        pedido.addDetallePedido(2, bebida);

        System.out.println("=== 1) Total del pedido (Pedido implements Calculable.calcularTotal + atributo total) ===");
        pedido.calcularTotal();
        System.out.printf("Total del pedido #%d: $ %.2f%n%n", pedido.getId(), pedido.getTotal());

        System.out.println("=== 2) Productos disponibles (disponible=true y stock > 0) ===");
        mostrarProductosDisponibles(catalogo);

        System.out.println("=== 3) Cantidad de items del pedido ===");
        System.out.println("Detalle: " + pedido.resumenCantidadesPorProducto());
        System.out.printf("Cantidad total de items: %d%n%n", pedido.calcularCantidadItems());

        System.out.println("=== 4) Productos con stock menor a 5 ===");
        mostrarProductosBajoStock(catalogo, 5);
    }

    private static List<Producto> crearCatalogo() {
        Categoria comida = new Categoria(1L, "Comida", "Platos y snacks");
        Categoria bebida = new Categoria(2L, "Bebidas", "Gaseosas y aguas");
        Categoria otros = new Categoria(3L, "Otros", "Accesorios");

        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto(1L, "Pancho", 1500.0, "Pancho especial", 20, "pancho.png", true, comida));
        productos.add(new Producto(2L, "Gaseosa cola", 800.0, "Bebida 500 ml", 12, "gaseosa.png", true, bebida));
        productos.add(new Producto(3L, "Agua mineral", 600.0, "Sin gas 1.5 L", 3, "agua.png", true, bebida));
        productos.add(new Producto(4L, "Servilletas", 400.0, "Paquete x50", 0, "servilletas.png", true, otros));
        productos.add(new Producto(5L, "Papas fritas", 900.0, "Bolsa chica", 4, "papas.png", true, comida));
        return productos;
    }

    private static void mostrarProductosDisponibles(List<Producto> productos) {
        productos.stream()
                .filter(Producto::estaDisponibleParaVenta)
                .forEach(p -> System.out.println(" - " + p));
        System.out.println();
    }

    private static void mostrarProductosBajoStock(List<Producto> productos, int umbral) {
        productos.stream()
                .filter(p -> p.getStock() < umbral)
                .forEach(p -> System.out.println(" - " + p.getNombre() + " | stock=" + p.getStock()));
        System.out.println();
    }

    private static Producto buscarPorNombre(List<Producto> productos, String nombre) {
        return productos.stream()
                .filter(p -> nombre.equalsIgnoreCase(p.getNombre()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + nombre));
    }
}
