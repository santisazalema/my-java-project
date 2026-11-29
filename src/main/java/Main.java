import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();
        inventario.agregarProducto(new Producto(101, "Laptop", 5, 1200.00));
        inventario.agregarProducto(new Producto(102, "Mouse", 50, 25.50));

        try (Scanner scanner = new Scanner(System.in)) {
            int opcion = 0;
            System.out.println("--- GESTOR DE INVENTARIO ---");

            while (opcion != 6) {
                mostrarMenu();
                opcion = leerEntero(scanner, "Ingrese su opcion: ");
                switch (opcion) {
                    case 1 -> listarProductos(inventario);
                    case 2 -> agregarNuevoProducto(inventario, scanner);
                    case 3 -> actualizarCantidadProducto(inventario, scanner);
                    case 4 -> actualizarPrecioProducto(inventario, scanner);
                    case 5 -> eliminarProducto(inventario, scanner);
                    case 6 -> System.out.println("Saliendo del sistema.");
                    default -> System.out.println("Opcion no valida. Intente de nuevo.");
                }
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n[MENU]");
        System.out.println("1. Listar todos los productos");
        System.out.println("2. Agregar nuevo producto");
        System.out.println("3. Actualizar cantidad de producto");
        System.out.println("4. Actualizar precio de producto");
        System.out.println("5. Eliminar producto");
        System.out.println("6. Salir");
    }

    private static void listarProductos(Inventario inventario) {
        List<Producto> productos = inventario.getProductos();
        if (productos.isEmpty()) {
            System.out.println("El inventario esta vacio.");
            return;
        }
        System.out.println("\n--- INVENTARIO ACTUAL ---");
        productos.forEach(System.out::println);
        System.out.println("-------------------------");
    }

    private static void agregarNuevoProducto(Inventario inventario, Scanner scanner) {
        try {
            int id = leerEntero(scanner, "ID: ");
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            int cantidad = leerEntero(scanner, "Cantidad: ");
            double precio = leerDecimal(scanner, "Precio: ");
            inventario.agregarProducto(new Producto(id, nombre, cantidad, precio));
            System.out.println("Producto agregado correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void actualizarCantidadProducto(Inventario inventario, Scanner scanner) {
        try {
            int id = leerEntero(scanner, "ID del producto: ");
            int cantidad = leerEntero(scanner, "Nueva cantidad: ");
            if (inventario.actualizarCantidad(id, cantidad)) {
                System.out.println("Cantidad actualizada.");
            } else {
                System.out.println("Producto no encontrado.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void actualizarPrecioProducto(Inventario inventario, Scanner scanner) {
        try {
            int id = leerEntero(scanner, "ID del producto: ");
            double precio = leerDecimal(scanner, "Nuevo precio: ");
            if (inventario.actualizarPrecio(id, precio)) {
                System.out.println("Precio actualizado.");
            } else {
                System.out.println("Producto no encontrado.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void eliminarProducto(Inventario inventario, Scanner scanner) {
        int id = leerEntero(scanner, "ID del producto a eliminar: ");
        if (inventario.eliminarProducto(id)) {
            System.out.println("Producto eliminado.");
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    private static int leerEntero(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Ingrese un numero entero.");
            }
        }
    }

    private static double leerDecimal(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Ingrese un numero valido.");
            }
        }
    }
}
