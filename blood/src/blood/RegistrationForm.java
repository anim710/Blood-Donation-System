package blood;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegistrationForm extends JFrame {
    private JTextField usernameField;
    private JTextField nameField;
    private JTextField phoneField;
    private JTextField addressField;
    private JPasswordField passwordField;

    public RegistrationForm() {
        setTitle("Registration");
        setSize(800, 600);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        setContentPane(new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Image background = new ImageIcon(getClass().getResource("all page background image.png")).getImage();
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
            private static final long serialVersionUID = 1L;
        });

        initComponents();
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Registration");
        titleLabel.setForeground(Color.PINK);
        constraints.gridx = 1;
        constraints.gridy = 0;
        constraints.gridwidth = 2;
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(titleLabel, constraints);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setForeground(Color.BLACK);
        constraints.gridx = 1;
        constraints.gridy = 1;
        add(usernameLabel, constraints);

        usernameField = new JTextField(20);
        usernameField.setBackground(Color.PINK);
        constraints.gridx = 1;
        constraints.gridy = 1;
        add(usernameField, constraints);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setForeground(Color.BLACK);
        constraints.gridx = 1;
        constraints.gridy = 2;
        add(nameLabel, constraints);

        nameField = new JTextField(20);
        nameField.setBackground(Color.PINK);
        constraints.gridx = 1;
        constraints.gridy = 2;
        add(nameField, constraints);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setForeground(Color.BLACK);
        constraints.gridx = 1;
        constraints.gridy = 3;
        add(phoneLabel, constraints);

        phoneField = new JTextField(20);
        phoneField.setBackground(Color.PINK);
        constraints.gridx = 1;
        constraints.gridy = 3;
        add(phoneField, constraints);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setForeground(Color.BLACK);
        constraints.gridx = 1;
        constraints.gridy = 4;
        add(addressLabel, constraints);

        addressField = new JTextField(20);
        addressField.setBackground(Color.PINK);
        constraints.gridx = 1;
        constraints.gridy = 4;
        add(addressField, constraints);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setForeground(Color.BLACK);
        constraints.gridx = 1;
        constraints.gridy = 5;
        add(passwordLabel, constraints);

        passwordField = new JPasswordField(20);
        passwordField.setBackground(Color.PINK);
        constraints.gridx = 1;
        constraints.gridy = 5;
        add(passwordField, constraints);

        JButton registerButton = new JButton("Register");
        constraints.gridx = 1;
        constraints.gridy = 6;
        constraints.gridwidth = 2;
        add(registerButton, constraints);

        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerUser();
            }
        });
    }

    private void registerUser() {
        String username = usernameField.getText();
        String name = nameField.getText();
        String phone = phoneField.getText();
        String address = addressField.getText();
        String password = new String(passwordField.getPassword());

        try {
            Connection connection = Db.connect();

            String sql = "INSERT INTO admin (username, name, phone, address, password) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, username);
            statement.setString(2, name);
            statement.setString(3, phone);
            statement.setString(4, address);
            statement.setString(5, password);

            int rowsAffected = statement.executeUpdate();

            if (rowsAffected > 0) {
                JOptionPane.showMessageDialog(null, "Registration successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Registration failed!", "Error", JOptionPane.ERROR_MESSAGE);
            }

            connection.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new RegistrationForm().setVisible(true);
        });
    }

    private static final long serialVersionUID = 1L;
}
