package blood;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ResultForm extends JFrame {
    private JTextArea resultArea;

    public ResultForm(String bloodGroup) {
        setTitle("Search Results");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents(bloodGroup);
    }

    private void initComponents(String bloodGroup) {
        setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Search Results for Blood Group: " + bloodGroup);
        titleLabel.setForeground(Color.BLACK);
        constraints.gridx = 0;
        constraints.gridy = 0;
        constraints.gridwidth = 2;
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(titleLabel, constraints);

        resultArea = new JTextArea(10, 30);
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        constraints.gridx = 0;
        constraints.gridy = 1;
        constraints.gridwidth = 2;
        add(scrollPane, constraints);

        displaySearchResults(bloodGroup);
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));
    }

    public void displaySearchResults(String bloodGroup) {
        try {
            Connection connection = Db.connect();

            String sql = "SELECT name, phone, donationdate FROM adddonor WHERE bloodgroup=?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, bloodGroup);

            ResultSet resultSet = statement.executeQuery();

            resultArea.setText(""); 

            boolean foundResults = false;

            while (resultSet.next()) {
                foundResults = true;
                String name = resultSet.getString("name");
                String phone = resultSet.getString("phone");
                String donationDate = resultSet.getString("donationdate");

                resultArea.append("Name: " + name + "\n");
                resultArea.append("Phone: " + phone + "\n");
                resultArea.append("Last Donation Date: " + donationDate + "\n");
                resultArea.append("\n");
            }

            if (!foundResults) {
                resultArea.setText("No available donors with this blood type.");
            }

            connection.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private static final long serialVersionUID = 1L;
}
