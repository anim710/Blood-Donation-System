package blood;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;


public class AddDonorForm extends JFrame {
    private JTextField nameField;
    private JTextField bloodGroupField;
    private JTextField lastDonationField;
    private JTextField phoneNumberField;

    public AddDonorForm() {
        setTitle("Add Donor");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Add Donor");
        titleLabel.setForeground(Color.PINK);
        constraints.gridx = 1;
        constraints.gridy = 0;
        constraints.gridwidth = 2;
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        add(titleLabel, constraints);

        JLabel nameLabel = new JLabel("Name:");
        constraints.gridx = 1;
        constraints.gridy = 1;
       // constraints.anchor = GridBagConstraints.WEST;
        add(nameLabel, constraints);

        nameField = new JTextField(20);
        constraints.gridx = 1;
        constraints.gridy = 1;
       // constraints.anchor = GridBagConstraints.WEST;
        add(nameField, constraints);

        JLabel bloodGroupLabel = new JLabel("Blood Group:");
        constraints.gridx = 1;
        constraints.gridy = 2;
        add(bloodGroupLabel, constraints);

        bloodGroupField = new JTextField(20);
        constraints.gridx = 1;
        constraints.gridy = 2;
       // constraints.anchor = GridBagConstraints.WEST;
        add(bloodGroupField, constraints);

        JLabel lastDonationLabel = new JLabel("Last Donation Date:");
        constraints.gridx = 1;
        constraints.gridy = 3;
        add(lastDonationLabel, constraints);

        lastDonationField = new JTextField(20);
        constraints.gridx = 1;
        constraints.gridy = 3;
       // constraints.anchor = GridBagConstraints.WEST;
        add(lastDonationField, constraints);

        JLabel phoneNumberLabel = new JLabel("Phone Number:");
        constraints.gridx = 1;
        constraints.gridy = 4;
        add(phoneNumberLabel, constraints);

        phoneNumberField = new JTextField(20);
        constraints.gridx = 1;
        constraints.gridy = 4;
       // constraints.anchor = GridBagConstraints.WEST;
        add(phoneNumberField, constraints);

        JButton saveButton = new JButton("Save");
        constraints.gridx = 1;
        constraints.gridy = 5;
        constraints.gridwidth = 2;
        add(saveButton, constraints);

        JButton clearButton = new JButton("Clear");
        constraints.gridx = 1;
        constraints.gridy = 6;
        constraints.gridwidth = 2;
        add(clearButton, constraints);

        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveDataToDatabase();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });
    }

    private void saveDataToDatabase() {
        try {
            Connection connection = Db.connect();

            String name = nameField.getText();
            String bloodGroup = bloodGroupField.getText();
            String lastDonation = lastDonationField.getText();
            String phoneNumber = phoneNumberField.getText();

            
            String sql;
            PreparedStatement statement;

           
            if (phoneNumber.isEmpty()) {
                
                sql = "INSERT INTO adddonor (name, bloodgroup, donationdate) VALUES (?, ?, ?)";
                statement = connection.prepareStatement(sql);
                statement.setString(1, name);
                statement.setString(2, bloodGroup);
                statement.setString(3, lastDonation);
            } else {
                
                sql = "INSERT INTO adddonor (name, bloodgroup, donationdate, phone) VALUES (?, ?, ?, ?)";
                statement = connection.prepareStatement(sql);
                statement.setString(1, name);
                statement.setString(2, bloodGroup);
                statement.setString(3, lastDonation);
                statement.setString(4, phoneNumber);
            }

            
            int rowsInserted = statement.executeUpdate();
            if (rowsInserted > 0) {
                JOptionPane.showMessageDialog(null, "Data saved successfully.");
            }

            connection.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        nameField.setText("");
        bloodGroupField.setText("");
        lastDonationField.setText("");
        phoneNumberField.setText("");
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AddDonorForm().setVisible(true);
        });
    }

    private static final long serialVersionUID = 1L;
}
