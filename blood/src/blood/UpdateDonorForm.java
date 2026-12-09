package blood;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class UpdateDonorForm extends JFrame {
    private JTextField nameField;
    private JTextField bloodGroupField;
    private JTextField phoneNumberField;
    private JTextField updatedNameField;
    private JTextField updatedBloodGroupField;
    private JTextField updatedLastDonationField;
    private JTextField updatedPhoneField;

    public UpdateDonorForm() {
        setTitle("Update Donor");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Update Donor");
        titleLabel.setForeground(Color.PINK);
        constraints.gridx = 1;
        constraints.gridy = 0;
        constraints.gridwidth = 2;
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(titleLabel, constraints);

        JLabel nameLabel = new JLabel("Donor Name:");
        nameLabel.setHorizontalAlignment(SwingConstants.CENTER); 
        constraints.gridx = 1;
        constraints.gridy = 1;
        add(nameLabel, constraints);

        nameField = new JTextField(30);
        constraints.gridx = 1;
        add(nameField, constraints);

        JLabel bloodGroupLabel = new JLabel("Blood Group:");
        bloodGroupLabel.setHorizontalAlignment(SwingConstants.CENTER); 
        constraints.gridx = 1;
        constraints.gridy = 2;
        add(bloodGroupLabel, constraints);

        bloodGroupField = new JTextField(30);
        constraints.gridx = 1;
        add(bloodGroupField, constraints);

        JLabel phoneNumberLabel = new JLabel("Phone Number:");
        phoneNumberLabel.setHorizontalAlignment(SwingConstants.CENTER); 
        constraints.gridx = 1;
        constraints.gridy = 3;
        add(phoneNumberLabel, constraints);

        phoneNumberField = new JTextField(30);
        constraints.gridx = 1;
        add(phoneNumberField, constraints);

        JLabel updatedNameLabel = new JLabel("Updated Name:");
        updatedNameLabel.setHorizontalAlignment(SwingConstants.CENTER); 
        constraints.gridx = 1;
        constraints.gridy = 4;
        add(updatedNameLabel, constraints);

        updatedNameField = new JTextField(30);
        constraints.gridx = 1;
        add(updatedNameField, constraints);

        JLabel updatedBloodGroupLabel = new JLabel("Updated Blood Group:");
        updatedBloodGroupLabel.setHorizontalAlignment(SwingConstants.CENTER); 
        constraints.gridx = 1;
        constraints.gridy = 5;
        add(updatedBloodGroupLabel, constraints);

        updatedBloodGroupField = new JTextField(30);
        constraints.gridx = 1;
        add(updatedBloodGroupField, constraints);

        JLabel updatedLastDonationLabel = new JLabel("Updated Last Donation Date:");
        updatedLastDonationLabel.setHorizontalAlignment(SwingConstants.CENTER); 
        constraints.gridx = 1;
        constraints.gridy = 6;
        add(updatedLastDonationLabel, constraints);

        updatedLastDonationField = new JTextField(30);
        constraints.gridx = 1;
        add(updatedLastDonationField, constraints);

        JLabel updatedPhoneLabel = new JLabel("Updated Phone:");
        updatedPhoneLabel.setHorizontalAlignment(SwingConstants.CENTER); 
        constraints.gridx = 1;
        constraints.gridy = 7;
        add(updatedPhoneLabel, constraints);

        updatedPhoneField = new JTextField(30);
        constraints.gridx = 1;
        add(updatedPhoneField, constraints);

        JButton updateButton = new JButton("Update");
        constraints.gridx = 1;
        constraints.gridy = 8;
        constraints.gridwidth = 2;
        add(updateButton, constraints);

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateDataInDatabase();
            }
        });
    }

    private void updateDataInDatabase() {
        try {
            Connection connection = Db.connect();

            String donorName = nameField.getText();
            String donorBloodGroup = bloodGroupField.getText();
            String donorPhoneNumber = phoneNumberField.getText(); 

            String updatedName = updatedNameField.getText();
            String updatedBloodGroup = updatedBloodGroupField.getText();
            String updatedLastDonation = updatedLastDonationField.getText();
            String updatedPhone = updatedPhoneField.getText();

            String sql = "UPDATE adddonor SET name = ?, bloodgroup = ?, donationdate = ?, phone = ? WHERE name = ? AND bloodgroup = ? AND phone = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, updatedName);
            statement.setString(2, updatedBloodGroup);
            statement.setString(3, updatedLastDonation);
            statement.setString(4, updatedPhone);
            statement.setString(5, donorName);
            statement.setString(6, donorBloodGroup); 
            statement.setString(7, donorPhoneNumber); 

            int rowsUpdated = statement.executeUpdate();
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Data updated successfully.");
                clearFields();
            } else {
                JOptionPane.showMessageDialog(null, "No data found for the specified donor.", "Error", JOptionPane.ERROR_MESSAGE);
            }

            connection.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        nameField.setText("");
        bloodGroupField.setText("");
        phoneNumberField.setText("");
        updatedNameField.setText("");
        updatedBloodGroupField.setText("");
        updatedLastDonationField.setText("");
        updatedPhoneField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new UpdateDonorForm().setVisible(true);
        });
    }
    private static final long serialVersionUID = 1L;
}
