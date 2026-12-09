package blood;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SearchBloodForm extends JFrame {
    private JComboBox<String> bloodGroupField;

    public SearchBloodForm() {
        setTitle("Search Blood");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        setLayout(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Search Blood");
        titleLabel.setForeground(Color.PINK);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
        constraints.gridx = 1;
        constraints.gridy = 0;
        constraints.gridwidth = 2;
        constraints.anchor = GridBagConstraints.CENTER;
        add(titleLabel, constraints);

        JLabel emptyLabel = new JLabel("");
        constraints.gridx = 0;
        constraints.gridy = 1;
        constraints.anchor = GridBagConstraints.CENTER;
        add(emptyLabel, constraints);

        JLabel bloodGroupLabel = new JLabel("Blood Group:");
        constraints.gridx = 1;
        constraints.gridy = 1;
        constraints.anchor = GridBagConstraints.CENTER;
        add(bloodGroupLabel, constraints);

        String[] bloodTypes = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        bloodGroupField = new JComboBox<>(bloodTypes);
        bloodGroupField.setSelectedIndex(0);

        DefaultListCellRenderer renderer = new DefaultListCellRenderer();
        renderer.setHorizontalAlignment(SwingConstants.CENTER);
        bloodGroupField.setRenderer(renderer);

        constraints.gridwidth = 2;
        constraints.gridx = 1;
        constraints.gridy = 2;
        constraints.anchor = GridBagConstraints.CENTER;
        add(bloodGroupField, constraints);

        JButton searchButton = new JButton("Search");
        constraints.gridx = 1;
        constraints.gridy = 3;
        constraints.gridwidth = 2;
        constraints.anchor = GridBagConstraints.CENTER;
        add(searchButton, constraints);

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String bloodGroup = (String) bloodGroupField.getSelectedItem();
                ResultForm resultForm = new ResultForm(bloodGroup);
                resultForm.setVisible(true);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SearchBloodForm().setVisible(true);
        });
    }

    private static final long serialVersionUID = 1L;
}

 

