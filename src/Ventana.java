import javax.swing.*;
import java.awt.*;

public class Ventana {

    private JFrame frame;
    private InventarioProductos inventario;

    // Tab 1

    private JSpinner spnId;
    private JTextField Nombre;
    private JTextField txtPrecio;
    private JButton btnAgregar;
    private JButton btnListar;
    private JList<String> listaTab1;
    private DefaultListModel<String> modeloLista1;

    // Tab 2

    private JList<String> listaTab2;
    private DefaultListModel<String> modeloLista2;
    private JButton btnOrdenarPrecio;
    private JButton btnOrdenarId;
    private JTextField txtBuscarId;
    private JButton btnBuscarId;
    private JTextField txtBuscarNombre;
    private JButton btnBuscarNombre;
    private JTabbedPane tabbedPane1;
    private JPanel panel1;
    private JTextField textField1;
    private JTextField textField2;
    private JButton agregarButton;
    private JButton listarButton;
    private JList list1;
    private JList list2;
    private JButton ordenarPorPrecioButton;
    private JButton ordenarPorIDButton;
    private JTextField textField3;
    private JTextField textField4;
    private JButton buscarIDButton;
    private JButton buscarNombreButton;
    private JLabel nombreLabel;

    public Ventana() {

        inventario = new InventarioProductos();
        frame = new JFrame("Inventario de Productos");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 450);
        frame.setLocationRelativeTo(null);
        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Productos", crearPanelTab1());
        tabs.add("Ordenar / Buscar", crearPanelTab2());
        frame.add(tabs);
        actualizarListas();
        frame.setVisible(true);
    }

    // tab 1

    private JPanel crearPanelTab1() {

        JPanel panel = new JPanel(new BorderLayout());
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.add(new JLabel("ID:"));
        spnId = new JSpinner(new SpinnerNumberModel(6, 1, 9999, 1));
        form.add(spnId);
        form.add(new JLabel("Nombre:"));
        Nombre = new JTextField();
        form.add(Nombre);
        form.add(new JLabel("Precio:"));
        txtPrecio = new JTextField();
        form.add(txtPrecio);
        btnAgregar = new JButton("Agregar");
        btnListar = new JButton("Listar");
        form.add(btnAgregar);
        form.add(btnListar);
        panel.add(form, BorderLayout.NORTH);
        modeloLista1 = new DefaultListModel<>();
        listaTab1 = new JList<>(modeloLista1);
        panel.add(new JScrollPane(listaTab1), BorderLayout.CENTER);
        btnAgregar.addActionListener(e -> agregarProducto());
        btnListar.addActionListener(e -> actualizarListas());
        return panel;

    }

    // tab 2

    private JPanel crearPanelTab2() {

        JPanel panel = new JPanel(new BorderLayout());
        modeloLista2 = new DefaultListModel<>();
        listaTab2 = new JList<>(modeloLista2);
        panel.add(new JScrollPane(listaTab2), BorderLayout.CENTER);
        JPanel panelOrden = new JPanel(new FlowLayout());
        btnOrdenarPrecio = new JButton("Ordenar por precio (desc)");
        btnOrdenarId = new JButton("Ordenar por ID");
        panelOrden.add(btnOrdenarPrecio);
        panelOrden.add(btnOrdenarId);
        panel.add(panelOrden, BorderLayout.NORTH);
        JPanel panelBusqueda = new JPanel(new GridLayout(2, 3, 5, 5));
        panelBusqueda.add(new JLabel("Buscar ID:"));
        txtBuscarId = new JTextField();
        panelBusqueda.add(txtBuscarId);
        btnBuscarId = new JButton("Buscar ID");
        panelBusqueda.add(btnBuscarId);
        panelBusqueda.add(new JLabel("Buscar nombre:"));
        txtBuscarNombre = new JTextField();
        panelBusqueda.add(txtBuscarNombre);
        btnBuscarNombre = new JButton("Buscar nombre");
        panelBusqueda.add(btnBuscarNombre);
        panel.add(panelBusqueda, BorderLayout.SOUTH);
        btnOrdenarPrecio.addActionListener(e -> {
            inventario.ordenarPorPrecioDesc();
            actualizarListas();
        });

        btnOrdenarId.addActionListener(e -> {
            inventario.ordenarPorId();
            actualizarListas();

        });

        btnBuscarId.addActionListener(e -> buscarPorId());
        btnBuscarNombre.addActionListener(e -> buscarPorNombre());

        return panel;

    }

    // Logica

    private void agregarProducto() {

        try {

            int id = (int) spnId.getValue();
            String nombre = Nombre.getText().trim();
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Ingresa un nombre válido.");
                return;
            }

            Producto nuevo = new Producto(id, nombre, precio);
            if (inventario.agregarProducto(nuevo)) {
                JOptionPane.showMessageDialog(frame, "Producto agregado.");
                actualizarListas();

            } else {
                JOptionPane.showMessageDialog(frame, "Ya existe un producto con ese ID.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Precio inválido.");
        }

    }

    private void actualizarListas() {
        modeloLista1.clear();
        modeloLista2.clear();
        for (Producto p : inventario.listar()) {
            String s = p.toString();
            modeloLista1.addElement(s);
            modeloLista2.addElement(s);
        }

    }

    private void buscarPorId() {
        try {
            int id = Integer.parseInt(txtBuscarId.getText().trim());
            Producto p = inventario.buscarPorId(id);
            if (p == null) {
                JOptionPane.showMessageDialog(frame, "No se encontró producto con ese ID.");
            } else {
                JOptionPane.showMessageDialog(frame, p.toString());
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "ID inválido.");
        }

    }

    private void buscarPorNombre() {

        String nombre = txtBuscarNombre.getText().trim();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Ingresa un nombre.");
            return;

        }

        Producto p = inventario.buscarPorNombre(nombre);
        if (p == null) {
            JOptionPane.showMessageDialog(frame, "No se encontró producto con ese nombre.");
        } else {
            JOptionPane.showMessageDialog(frame, p.toString());
        }

    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Ventana1::new);
    }

}

