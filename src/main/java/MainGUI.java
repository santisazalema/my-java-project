import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainGUI {
    private final Inventario inventario;
    private final JFrame frame;
    private final JTextArea areaTexto;

    public MainGUI() {
        inventario = new Inventario();
        inventario.agregarProducto(new Producto(101, "Laptop", 5, 1200.00));
        inventario.agregarProducto(new Producto(102, "Mouse", 50, 25.50));

        frame = new JFrame("Gestor de Inventario");
        frame.setSize(520, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(8, 8));

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        areaTexto.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        frame.add(new JScrollPane(areaTexto), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(3, 2, 6, 6));
        JButton listarBtn = new JButton("Listar productos");
        JButton agregarBtn = new JButton("Agregar producto");
        JButton actualizarCantidadBtn = new JButton("Actualizar cantidad");
        JButton actualizarPrecioBtn = new JButton("Actualizar precio");
        JButton eliminarBtn = new JButton("Eliminar producto");
        JButton salirBtn = new JButton("Salir");

        panelBotones.add(listarBtn);
        panelBotones.add(agregarBtn);
        panelBotones.add(actualizarCantidadBtn);
        panelBotones.add(actualizarPrecioBtn);
        panelBotones.add(eliminarBtn);
        panelBotones.add(salirBtn);
        frame.add(panelBotones, BorderLayout.SOUTH);

        listarBtn.addActionListener(e -> refrescarLista());
        salirBtn.addActionListener(e -> frame.dispose());

        agregarBtn.addActionListener(e -> {
            try {
                String idStr = pedirDato("ID:");
                if (idStr == null) return;
                String nombre = pedirDato("Nombre:");
                if (nombre == null) return;
                String cantStr = pedirDato("Cantidad:");
                if (cantStr == null) return;
                String precioStr = pedirDato("Precio:");
                if (precioStr == null) return;

                inventario.agregarProducto(new Producto(
                    Integer.parseInt(idStr.trim()),
                    nombre,
                    Integer.parseInt(cantStr.trim()),
                    Double.parseDouble(precioStr.trim())
                ));
                refrescarLista();
            } catch (IllegalArgumentException ex) {
                mostrarError(ex.getMessage());
            }
        });

        actualizarCantidadBtn.addActionListener(e -> {
            try {
                String idStr = pedirDato("ID del producto:");
                if (idStr == null) return;
                String cantStr = pedirDato("Nueva cantidad:");
                if (cantStr == null) return;
                if (!inventario.actualizarCantidad(Integer.parseInt(idStr.trim()), Integer.parseInt(cantStr.trim()))) {
                    mostrarError("Producto no encontrado.");
                    return;
                }
                refrescarLista();
            } catch (IllegalArgumentException ex) {
                mostrarError(ex.getMessage());
            }
        });

        actualizarPrecioBtn.addActionListener(e -> {
            try {
                String idStr = pedirDato("ID del producto:");
                if (idStr == null) return;
                String precioStr = pedirDato("Nuevo precio:");
                if (precioStr == null) return;
                if (!inventario.actualizarPrecio(Integer.parseInt(idStr.trim()), Double.parseDouble(precioStr.trim()))) {
                    mostrarError("Producto no encontrado.");
                    return;
                }
                refrescarLista();
            } catch (IllegalArgumentException ex) {
                mostrarError(ex.getMessage());
            }
        });

        eliminarBtn.addActionListener(e -> {
            try {
                String idStr = pedirDato("ID del producto a eliminar:");
                if (idStr == null) return;
                if (!inventario.eliminarProducto(Integer.parseInt(idStr.trim()))) {
                    mostrarError("Producto no encontrado.");
                    return;
                }
                refrescarLista();
            } catch (NumberFormatException ex) {
                mostrarError("ID invalido.");
            }
        });

        refrescarLista();
        frame.setVisible(true);
    }

    private String pedirDato(String mensaje) {
        return JOptionPane.showInputDialog(frame, mensaje);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(frame, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void refrescarLista() {
        List<Producto> productos = inventario.getProductos();
        if (productos.isEmpty()) {
            areaTexto.setText("El inventario esta vacio.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Producto p : productos) {
            sb.append(p).append("\n");
        }
        areaTexto.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainGUI::new);
    }
}
