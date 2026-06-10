package app;

import javax.persistence.*;
import javax.swing.*;
import java.awt.*;

public class Login extends JFrame {

    private JTextField txtUsuario = new JTextField(20);
    private JPasswordField txtClave = new JPasswordField(20);
    private JButton btnIngresar = new JButton("Ingresar");

    public Login() {
        setTitle("");
        setSize(320, 160);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("  Usuario:"));
        add(txtUsuario);
        add(new JLabel("  Clave:"));
        add(txtClave);
        add(new JLabel(""));
        add(btnIngresar);

        btnIngresar.addActionListener(e -> validar());

        setVisible(true);
    }

    private void validar() {
        String usuario = txtUsuario.getText();
        String clave = new String(txtClave.getPassword());

        EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("jpaUnit");
        EntityManager em = emf.createEntityManager();

        try {
            StoredProcedureQuery sp = em
                .createStoredProcedureQuery("sp_login")
                .registerStoredProcedureParameter(1, String.class, ParameterMode.IN)
                .registerStoredProcedureParameter(2, String.class, ParameterMode.IN)
                .registerStoredProcedureParameter(3, Integer.class, ParameterMode.OUT)
                .setParameter(1, usuario)
                .setParameter(2, clave);

            sp.execute();
            int resultado = (int) sp.getOutputParameterValue(3);

            if (resultado > 0) {
                JOptionPane.showMessageDialog(this, 
                    "Bienvenido: " + usuario, 
                    "Acceso Permitido", 
                    JOptionPane.INFORMATION_MESSAGE);
                this.dispose(); // cierra el login
                new FrmManteProd(); // abre mantenimiento de productos
            } else {
                JOptionPane.showMessageDialog(this,
                    "Usuario o clave incorrectos",
                    "Acceso Denegado",
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage());
        } finally {
            em.close();
            emf.close();
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
