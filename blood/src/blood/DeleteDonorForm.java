package blood;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteDonorForm extends JFrame {
    private JTextField nameField;
    private JTextField bloodGroupField;
    private JTextField phoneNumberField;

    public DeleteDonorForm() {
        setTitle("Delete Donor");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Delete Donor");
        titleLabel.setForeground(Color.BLACK);
        constraints.gridx = 1;
        constraints.gridy = 0;
        constraints.gridwidth = 2;
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(titleLabel, constraints);

        JLabel nameLabel = new JLabel("Donor Name:");
        constraints.gridx = 1;
        constraints.gridy = 1;
        add(nameLabel, constraints);

        nameField = new JTextField(20);
        constraints.gridx = 1;
        add(nameField, constraints);

        JLabel bloodGroupLabel = new JLabel("Blood Group:");
        constraints.gridx = 1;
        constraints.gridy = 2;
        add(bloodGroupLabel, constraints);
        
        bloodGroupField = new JTextField(20);
        constraints.gridx = 1;
        add(bloodGroupField, constraints);
        
        JLabel phoneNumberLabel = new JLabel("Phone Number:");
        constraints.gridx = 1;
        constraints.gridy = 3;
        add(phoneNumberLabel, constraints);
        
        phoneNumberField = new JTextField(20);
        constraints.gridx = 1;
        add(phoneNumberField, constraints);

        JButton deleteButton = new JButton("Delete");
        constraints.gridx = 1;
        constraints.gridy = 4;
        constraints.gridwidth = 2;
        add(deleteButton, constraints);

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteDataFromDatabase();
            }
        });
    }

    private void deleteDataFromDatabase() {
        try {
            Connection connection = Db.connect();

            String donorName = nameField.getText();
            String donorPhoneNumber = phoneNumberField.getText(); 

            
            String sql;
            PreparedStatement statement;

           
            if (donorPhoneNumber.isEmpty()) {
                String donorBloodGroup = bloodGroupField.getText();
                sql = "DELETE FROM adddonor WHERE name = ? AND bloodgroup = ?";
                statement = connection.prepareStatement(sql);
                statement.setString(1, donorName);
                statement.setString(2, donorBloodGroup);
            } else {
                sql = "DELETE FROM adddonor WHERE name = ? AND phone = ?";
                statement = connection.prepareStatement(sql);
                statement.setString(1, donorName);
                statement.setString(2, donorPhoneNumber);
            }

            int rowsDeleted = statement.executeUpdate();
            if (rowsDeleted > 0) {
                JOptionPane.showMessageDialog(null, "Data deleted successfully.");
                nameField.setText(""); 
                bloodGroupField.setText(""); 
                phoneNumberField.setText(""); 
            } else {
                JOptionPane.showMessageDialog(null, "No data found for the specified donor.", "Error", JOptionPane.ERROR_MESSAGE);
            }

            connection.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DeleteDonorForm().setVisible(true);
        });
    }
    private static final long serialVersionUID = 1L;
}
