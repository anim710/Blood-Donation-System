package blood;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class AvailableDonorsForm extends JFrame {
    private JTextField enterDateField;

    public AvailableDonorsForm() {
        setTitle("Available Donors");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Available Donors");
        titleLabel.setForeground(Color.PINK);
        constraints.gridx = 1;
        constraints.gridy = 0;
        constraints.gridwidth = 2;
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(titleLabel, constraints);

        JLabel enterDateLabel = new JLabel("Enter Date (yyyy-mm-dd):");
        constraints.gridx = 1;
        constraints.gridy = 1;
        add(enterDateLabel, constraints);

        enterDateField = new JTextField(20);
        constraints.gridx = 1;
        constraints.gridwidth = 2;
        add(enterDateField, constraints);
        
        ImageIcon searchIcon = new ImageIcon(getClass().getResource("search.png"));

        JButton searchButton = new JButton("Search",searchIcon);
        constraints.gridx = 2;
        constraints.gridy = 2;
        constraints.gridwidth = 2;
        add(searchButton, constraints);

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchAvailableDonors();
            }
        });
    }

    private void searchAvailableDonors() {
        try {
            Connection connection = Db.connect();

            String enteredDateText = enterDateField.getText();

            SimpleDateFormat inputDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            Date enteredDate = inputDateFormat.parse(enteredDateText);

            Calendar calendar = Calendar.getInstance();
            calendar.setTime(enteredDate);
            calendar.add(Calendar.MONTH, -4);
            Date fourMonthsAgo = calendar.getTime();

            SimpleDateFormat sqlDateFormat = new SimpleDateFormat("yyyy-MM-dd");

            String sql = "SELECT name, phone, donationdate FROM adddonor WHERE donationdate <= ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, sqlDateFormat.format(fourMonthsAgo));

            ResultSet resultSet = statement.executeQuery();

            List<String> results = new ArrayList<>();

            while (resultSet.next()) {
                String name = resultSet.getString("name");
                String phone = resultSet.getString("phone");
                String donationDate = resultSet.getString("donationdate");

                results.add("Name: " + name + ", Phone: " + phone + ", Last Donation Date: " + donationDate);
            }

            connection.close();

            SwingUtilities.invokeLater(() -> {
                new RResultForm(results).setVisible(true);
            });
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AvailableDonorsForm availableDonorsForm = new AvailableDonorsForm();
            availableDonorsForm.setVisible(true);
            availableDonorsForm.addWindowListener(new WindowAdapter() {
                @Override
                public void windowClosed(WindowEvent e) {
                    SwingUtilities.invokeLater(() -> {
                        new AvailableDonorsForm().setVisible(true);
                    });
                }
            });
        });
    }
    private static final long serialVersionUID = 1L;
}
