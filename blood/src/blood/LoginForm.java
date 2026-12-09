package blood;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;

public class LoginForm extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginForm() {
        setTitle("Login Form");
        setSize(900, 600);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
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

        JLabel titleLabel = new JLabel("Blood Bank Management System");
        titleLabel.setForeground(Color.PINK);
        constraints.gridx = 1;
        constraints.gridy = 0;
        constraints.gridwidth = 2;
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(titleLabel, constraints);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setForeground(Color.BLACK);
        constraints.gridx = 0;
        constraints.gridy = 1;
        add(usernameLabel, constraints);

        usernameField = new JTextField(20);
        usernameField.setBackground(Color.PINK);
        constraints.gridx = 1;
        constraints.gridy = 1;
        add(usernameField, constraints);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setForeground(Color.BLACK);
        constraints.gridx = 0;
        constraints.gridy = 2;
        add(passwordLabel, constraints);

        passwordField = new JPasswordField(20);
        passwordField.setBackground(Color.PINK);
        constraints.gridx = 1;
        constraints.gridy = 2;
        add(passwordField, constraints);

        ImageIcon loginIcon = new ImageIcon(getClass().getResource("login.png"));
        ImageIcon exitIcon = new ImageIcon(getClass().getResource("exit.png"));
        ImageIcon createIcon = new ImageIcon(getClass().getResource("create.png"));

        JButton loginButton = new JButton("Login", loginIcon);
        constraints.gridx = 1;
        constraints.gridy = 3;
        constraints.gridwidth = 2;
        add(loginButton, constraints);

        JButton exitButton = new JButton("Exit", exitIcon);
        constraints.gridx = 1;
        constraints.gridy = 4;
        constraints.gridwidth = 2;
        add(exitButton, constraints);
        
        JButton createButton = new JButton("Create",createIcon);
        constraints.gridx = 1;
        constraints.gridy = 5;
        constraints.gridwidth = 2;
        add(createButton, constraints);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String enteredUsername = usernameField.getText();
                String enteredPassword = new String(passwordField.getPassword());

                if (authenticateUser(enteredUsername, enteredPassword)) {
                    logLoginTime(enteredUsername);
                    
                    new HomeForm().setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Wrong username or password", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int choice = JOptionPane.showConfirmDialog(null, "Do you really want to quit?", "Confirm Exit", JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
        
        createButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new RegistrationForm().setVisible(true);
            }
        });
    }

    private boolean authenticateUser(String enteredUsername, String enteredPassword) {
        try {
            Connection connection = Db.connect();

            String sql = "SELECT * FROM admin WHERE username=? AND password=?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, enteredUsername);
            statement.setString(2, enteredPassword);

            ResultSet resultSet = statement.executeQuery();
            boolean authenticated = resultSet.next();

            connection.close();

            return authenticated;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    private void logLoginTime(String enteredUsername) {
        try {
            Connection connection = Db.connect();

            String sql = "INSERT INTO record (username, logintime) VALUES (?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, enteredUsername);
            statement.setTimestamp(2, new Timestamp(System.currentTimeMillis()));

            statement.executeUpdate();

            connection.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }

    private static final long serialVersionUID = 1L;
}
