package blood;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class RResultForm extends JFrame {
    private JTable resultTable;
    private DefaultTableModel tableModel;

    public RResultForm(List<String> results) {
        setTitle("Search Results");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents(results);
    }

    private void initComponents(List<String> results) {
        setLayout(new BorderLayout());
        
        JLabel titleLabel = new JLabel("Search Results");
        titleLabel.setForeground(Color.BLACK);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);

        tableModel = new DefaultTableModel();
        tableModel.addColumn("Results");

        resultTable = new JTable(tableModel);
        resultTable.getTableHeader().setFont(resultTable.getTableHeader().getFont().deriveFont(Font.BOLD));

        for (String result : results) {
            tableModel.addRow(new Object[]{result});
        }

        JScrollPane scrollPane = new JScrollPane(resultTable);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        add(scrollPane, BorderLayout.CENTER);
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));
    }

    private static final long serialVersionUID = 1L;
}
