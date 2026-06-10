
package app;

import javax.persistence.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;
import model.Categoria;
import model.Producto;
import model.Proveedor;

public class FrmManteProd extends JFrame {

    private JTextField txtIdProd    = new JTextField(10);
    private JTextField txtNomProd   = new JTextField(25);
    private JComboBox<String> cboCategoria  = new JComboBox<>();
    private JTextField txtStock     = new JTextField(10);
    private JComboBox<String> cboProveedor  = new JComboBox<>();
    private JTextField txtPrecio    = new JTextField(10);
    private JTextArea  txtArea      = new JTextArea(10, 45);
    private JButton btnRegistrar    = new JButton("Registrar");
    private JButton btnBuscar       = new JButton("Buscar");
    private JButton btnListado      = new JButton("Listado");

    private EntityManagerFactory emf;
    private EntityManager em;

    public FrmManteProd() {
        emf = Persistence.createEntityManagerFactory("jpaUnit");
        em  = emf.createEntityManager();

        setTitle("Mantenimiento de Productos");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel pnlMain = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(4, 4, 4, 4);
        g.anchor = GridBagConstraints.WEST;

        // Fila 1 - Id Producto + Registrar
        g.gridx=0; g.gridy=0;
        pnlMain.add(new JLabel("Id. Producto:"), g);
        g.gridx=1;
        pnlMain.add(txtIdProd, g);
        g.gridx=2; g.gridwidth=1;
        pnlMain.add(btnRegistrar, g);

        // Fila 2 - Nom Producto + Buscar
        g.gridx=0; g.gridy=1; g.gridwidth=1;
        pnlMain.add(new JLabel("Nom. Producto:"), g);
        g.gridx=1;
        pnlMain.add(txtNomProd, g);
        g.gridx=2;
        pnlMain.add(btnBuscar, g);

        // Fila 3 - Categoria
        g.gridx=0; g.gridy=2;
        pnlMain.add(new JLabel("Categoria"), g);
        g.gridx=1;
        pnlMain.add(cboCategoria, g);

        // Fila 4 - Stock + Proveedor
        g.gridx=0; g.gridy=3;
        pnlMain.add(new JLabel("Stock:"), g);
        g.gridx=1;
        JPanel pnlStock = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        pnlStock.add(txtStock);
        pnlStock.add(new JLabel("  Proveedor:"));
        pnlStock.add(cboProveedor);
        pnlMain.add(pnlStock, g);

        // Fila 5 - Precio
        g.gridx=0; g.gridy=4;
        pnlMain.add(new JLabel("Precio:"), g);
        g.gridx=1;
        pnlMain.add(txtPrecio, g);

        // Area texto
        txtArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtArea);

        // Panel sur - Listado
        JPanel pnlSur = new JPanel();
        pnlSur.add(btnListado);

        // Agregar todo al frame
        setLayout(new BorderLayout(5, 5));
        add(pnlMain, BorderLayout.NORTH);
        add(scroll,  BorderLayout.CENTER);
        add(pnlSur,  BorderLayout.SOUTH);

        // Cargar combos
        cargarCategorias();
        cargarProveedores();

        // Eventos
        btnRegistrar.addActionListener(e -> registrar());
        btnBuscar.addActionListener(e -> buscar());
        btnListado.addActionListener(e -> listar());

        pack();
        setVisible(true);
    }

    private void cargarCategorias() {
        cboCategoria.addItem("Seleccio...");
        List<Categoria> lista = em.createQuery(
            "select c from Categoria c", Categoria.class
        ).getResultList();
        for (Categoria c : lista)
            cboCategoria.addItem(c.getIdcategoria() + "-" + c.getDescripcion());
    }

    private void cargarProveedores() {
        cboProveedor.addItem("Seleccione");
        List<Proveedor> lista = em.createQuery(
            "select p from Proveedor p", Proveedor.class
        ).getResultList();
        for (Proveedor p : lista)
            cboProveedor.addItem(p.getIdproveedor() + "-" + p.getNombreRs());
    }

    private void registrar() {
        try {
            String idProd  = txtIdProd.getText();
            String desProd = txtNomProd.getText();
            int    stkProd = Integer.parseInt(txtStock.getText());
            double preProd = Double.parseDouble(txtPrecio.getText());

            String catSel = cboCategoria.getSelectedItem().toString();
            int idCat = Integer.parseInt(catSel.split("-")[0]);
            Categoria cat = em.find(Categoria.class, idCat);

            String provSel = cboProveedor.getSelectedItem().toString();
            int idProv = Integer.parseInt(provSel.split("-")[0]);
            Proveedor prov = em.find(Proveedor.class, idProv);

            Producto p = new Producto();
            p.setIdProd(idProd);
            p.setDesProd(desProd);
            p.setStkProd(stkProd);
            p.setPreProd(preProd);
            p.setEstProd(1);
            p.setCategoria(cat);
            p.setProveedor(prov);

            em.getTransaction().begin();
            em.persist(p);
            em.getTransaction().commit();

            JOptionPane.showMessageDialog(this, "Producto registrado!");
            limpiar();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void buscar() {
        String id = txtIdProd.getText();
        Producto p = em.find(Producto.class, id);
        if (p != null) {
            txtNomProd.setText(p.getDesProd());
            txtStock.setText(String.valueOf(p.getStkProd()));
            txtPrecio.setText(String.valueOf(p.getPreProd()));
            txtArea.setText(
                "Id Producto : " + p.getIdProd() + "\n" +
                "Descripcicon: " + p.getDesProd() + "\n" +
                "Stock  : "      + p.getStkProd() + "\n" +
                "Precio : "      + p.getPreProd() + "\n" +
                "Categoria: "    + p.getCategoria().getIdcategoria() 
                                 + "-" + p.getCategoria().getDescripcion() + "\n" +
                "Estado : "      + p.getEstProd() + "\n" +
                "Id Proveedor: " + p.getProveedor().getIdproveedor() 
                                 + "-" + p.getProveedor().getNombreRs()
            );
        } else {
            JOptionPane.showMessageDialog(this, "Producto no encontrado");
        }
    }

    private void listar() {
        List<Producto> lista = em.createQuery(
            "select p from Producto p", Producto.class
        ).getResultList();
        txtArea.setText("");
        for (Producto p : lista) {
            txtArea.append("*******************************\n");
            txtArea.append("Id Producto : " + p.getIdProd() + "\n");
            txtArea.append("Descripcicon: " + p.getDesProd() + "\n");
            txtArea.append("Stock  : "      + p.getStkProd() + "\n");
            txtArea.append("Precio : "      + p.getPreProd() + "\n");
            txtArea.append("Categoria: "    + p.getCategoria().getIdcategoria() 
                         + "-" + p.getCategoria().getDescripcion() + "\n");
            txtArea.append("Estado : "      + p.getEstProd() + "\n");
            txtArea.append("Id Proveedor: " + p.getProveedor().getIdproveedor() 
                         + "-" + p.getProveedor().getNombreRs() + "\n");
        }
    }

    private void limpiar() {
        txtIdProd.setText("");
        txtNomProd.setText("");
        txtStock.setText("");
        txtPrecio.setText("");
        cboCategoria.setSelectedIndex(0);
        cboProveedor.setSelectedIndex(0);
    }

    public static void main(String[] args) {
        new FrmManteProd();
    }
}