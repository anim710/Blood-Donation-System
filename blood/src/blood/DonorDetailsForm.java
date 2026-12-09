package blood;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DonorDetailsForm extends JFrame {
    private JTable donorTable;
    private DefaultTableModel tableModel;

    public DonorDetailsForm() {
        setTitle("Donor Details");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Donor Details");
        titleLabel.setForeground(Color.PINK);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel();
        tableModel.addColumn("Name");
        tableModel.addColumn("Blood Group");
        tableModel.addColumn("Phone");
        tableModel.addColumn("Last Donation Date");

        donorTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(donorTable);
        add(scrollPane, BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadDonorDetails();
            }
        });
        add(refreshButton, BorderLayout.SOUTH);

        loadDonorDetails();
    }

    private void loadDonorDetails() {
        tableModel.setRowCount(0); 

        try {
            Connection connection = Db.connect();

            String sql = "SELECT name, bloodgroup, phone, donationdate FROM adddonor";
            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String name = resultSet.getString("name");
                String bloodGroup = resultSet.getString("bloodgroup");
                String phone = resultSet.getString("phone");
                String donationDate = resultSet.getString("donationdate");

                tableModel.addRow(new Object[]{name, bloodGroup, phone, donationDate});
            }

            connection.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DonorDetailsForm().setVisible(true);
        });
    }
    private static final long serialVersionUID = 1L;
}

