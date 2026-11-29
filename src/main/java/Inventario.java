import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventario {
    private final List<Producto> listaProductos;

    public Inventario() {
        this.listaProductos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        if (producto == null) throw new IllegalArgumentException("El producto no puede ser nulo.");
        if (buscarProducto(producto.getId()) != null) {
            throw new IllegalArgumentException("Ya existe un producto con ID " + producto.getId() + ".");
        }
        listaProductos.add(producto);
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(listaProductos);
    }

    public Producto buscarProducto(int id) {
        for (Producto p : listaProductos) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public boolean actualizarCantidad(int id, int nuevaCantidad) {
        if (nuevaCantidad < 0) throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        Producto p = buscarProducto(id);
        if (p == null) return false;
        p.setCantidad(nuevaCantidad);
        return true;
    }

    public boolean actualizarPrecio(int id, double nuevoPrecio) {
        if (nuevoPrecio < 0) throw new IllegalArgumentException("El precio no puede ser negativo.");
        Producto p = buscarProducto(id);
        if (p == null) return false;
        p.setPrecio(nuevoPrecio);
        return true;
    }

    public boolean eliminarProducto(int id) {
        return listaProductos.removeIf(p -> p.getId() == id);
    }
}
