import javax.swing.*;

public class Ventana extends JFrame {

    private InventarioProductos inventario;
    private JTabbedPane tabbedPane1;
    private JPanel panel1;
    private JList lstProducto;
    private JButton btnOrdenarPorId;
    private JButton btnOrdenarPorNombre;
    private JButton btnOrdenarDescendente;

    public Ventana() {
        inventario = new InventarioProductos();
        setContentPane(tabbedPane1);
        setTitle("Inventario de Productos");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        configurarEventos();
        actualizarLista();
    }

    private void configurarEventos() {

        btnOrdenarPorId.addActionListener(e -> {
            inventario.ordenarPorId();
            actualizarLista();
            JOptionPane.showMessageDialog(this, "Productos ordenados por ID");
        });

        btnOrdenarPorNombre.addActionListener(e -> {
            {
                inventario.getProductos().sort((p1, p2) ->
                        p1.getNombre().compareToIgnoreCase(p2.getNombre()));
                actualizarLista();
                JOptionPane.showMessageDialog(this, "Productos ordenados por nombre");
            }
        });
    }

    private void actualizarLista() {
        DefaultListModel<String> modelo = new DefaultListModel<>();

        for (Producto p : inventario.getProductos()) {
            modelo.addElement(p.toString());
        }

        lstProducto.setModel(modelo);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Ventana().setVisible(true);
        });
    }
}