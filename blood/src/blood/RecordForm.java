package blood;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class RecordForm extends JFrame {
    private JTable recordTable;
    private DefaultTableModel tableModel;

    public RecordForm() {
        setTitle("Last Login Record");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        loadLastLoginRecord();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        JLabel titleLabel = new JLabel("Last Login Record");
        titleLabel.setForeground(Color.PINK);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel();
        tableModel.addColumn("Username");
        tableModel.addColumn("Login Time");

        recordTable = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(recordTable);
        add(scrollPane, BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());
        add(closeButton, BorderLayout.SOUTH);
    }

    private void loadLastLoginRecord() {
        try {
            Connection connection = Db.connect();

            String sql = "SELECT username, logintime FROM record ORDER BY logintime DESC LIMIT 1";
            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                String enteredUsername = resultSet.getString("username");
                tableModel.addRow(new Object[]{enteredUsername, resultSet.getTimestamp("logintime")});
            }

            connection.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new RecordForm().setVisible(true);
        });
    }
    private static final long serialVersionUID = 1L;
}
