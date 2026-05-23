import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Login {
    private static final String[][] USUARIOS = {
            {"admin", "12345"},
            {"usuario", "abc123"},
            {"invitado", "0000"}
    };

    public boolean validar(String usuario, String password) {
        if (usuario == null || password == null) {
            return false;
        }
        for (String[] registro : USUARIOS) {
            if (registro.length >= 2 && usuario.equals(registro[0]) && password.equals(registro[1])) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Login::crearYMostrarUI);
    }

    private static void crearYMostrarUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        JFrame frame = new JFrame("Inicio de sesión");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        JLabel titulo = new JLabel("Iniciar sesión");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 18f));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        form.add(titulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        form.add(new JLabel("Usuario:"), gbc);

        JTextField usuarioField = new JTextField(18);
        gbc.gridx = 1;
        form.add(usuarioField, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        form.add(new JLabel("Contraseña:"), gbc);

        JPasswordField passwordField = new JPasswordField(18);
        gbc.gridx = 1;
        form.add(passwordField, gbc);

        JLabel estado = new JLabel(" ");
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        form.add(estado, gbc);

        JButton ingresarBtn = new JButton("Ingresar");
        JButton limpiarBtn = new JButton("Limpiar");
        JPanel acciones = new JPanel();
        acciones.add(ingresarBtn);
        acciones.add(limpiarBtn);

        frame.getContentPane().setLayout(new BorderLayout(10, 10));
        frame.getContentPane().add(form, BorderLayout.CENTER);
        frame.getContentPane().add(acciones, BorderLayout.SOUTH);

        Login login = new Login();

        Runnable intentarLogin = () -> {
            String usuario = usuarioField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (usuario.isEmpty() || password.isEmpty()) {
                estado.setText("Completa usuario y contraseña.");
                return;
            }

            if (login.validar(usuario, password)) {
                estado.setText("Acceso correcto. Bienvenido, " + usuario + ".");
                ingresarBtn.setEnabled(false);
                usuarioField.setEnabled(false);
                passwordField.setEnabled(false);
            } else {
                estado.setText("Usuario o contraseña incorrectos.");
                passwordField.setText("");
                passwordField.requestFocusInWindow();
            }
        };

        ingresarBtn.addActionListener(e -> intentarLogin.run());
        limpiarBtn.addActionListener(e -> {
            usuarioField.setText("");
            passwordField.setText("");
            estado.setText(" ");
            usuarioField.requestFocusInWindow();
        });

        usuarioField.addActionListener(e -> passwordField.requestFocusInWindow());
        passwordField.addActionListener(e -> intentarLogin.run());

        frame.setPreferredSize(new Dimension(380, 230));
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
