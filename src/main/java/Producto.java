public class Producto {
    private final int id;
    private String nombre;
    private int cantidad;
    private double precio;

    public Producto(int id, String nombre, int cantidad, double precio) {
        if (id <= 0) throw new IllegalArgumentException("El ID debe ser mayor a cero.");
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("El nombre no puede estar vacio.");
        if (cantidad < 0) throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        if (precio < 0) throw new IllegalArgumentException("El precio no puede ser negativo.");
        this.id = id;
        this.nombre = nombre.trim();
        this.cantidad = cantidad;
        this.precio = precio;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    public double getPrecio() { return precio; }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("El nombre no puede estar vacio.");
        this.nombre = nombre.trim();
    }

    public void setCantidad(int cantidad) {
        if (cantidad < 0) throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        this.cantidad = cantidad;
    }

    public void setPrecio(double precio) {
        if (precio < 0) throw new IllegalArgumentException("El precio no puede ser negativo.");
        this.precio = precio;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Nombre: %s | Cantidad: %d | Precio: $%.2f", id, nombre, cantidad, precio);
    }
}
